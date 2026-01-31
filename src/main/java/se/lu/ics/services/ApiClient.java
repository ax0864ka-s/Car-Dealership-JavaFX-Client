package se.lu.ics.services;

/**
 * A client for making HTTP requests to a REST API using Java's HttpClient.
 * Supports SSL/TLS connections and certificate-based authentication.
 */
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;

public class ApiClient {

    private final HttpClient httpClient;
    private final String baseUrl;

    /**
     * Creates an instance of ApiClient with a specified base URL.
     * Initializes an HttpClient with SSL/TLS support using a provided certificate.
     */
    public ApiClient(String baseUrl) {
        // Create an SSLContext to establish secure connections for the HttpClient
        SSLContext sslContext;
        
        // Load an X.509 certificate from the resources folder
        try (var certStream = getClass().getResourceAsStream("/certs/localhost.crt")) {
            CertificateFactory cf = CertificateFactory.getInstance("X.509");
            X509Certificate cert;
            cert = (X509Certificate) cf.generateCertificate(certStream);

            // Create an in-memory TrustStore and add the cert
            KeyStore trustStore = KeyStore.getInstance(KeyStore.getDefaultType());
            trustStore.load(null); // Initialize empty keystore
            trustStore.setCertificateEntry("localhost", cert);

            // Create TrustManager from in-memory TrustStore
            TrustManagerFactory tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            tmf.init(trustStore);

            // Create SSLContext with this TrustManager
            sslContext = SSLContext.getInstance("TLS");
            sslContext.init(null, tmf.getTrustManagers(), new SecureRandom());

        }
        catch (Exception e) {
            throw new RuntimeException("Failed to load certificate", e);
        }
        
        // Configure and build the HttpClient with the SSLContext
        this.httpClient = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .connectTimeout(Duration.ofSeconds(10))
                .sslContext(sslContext)
                .build();
        this.baseUrl = baseUrl;
    }

    /**
     * Sends a GET request to the specified API endpoint.
     * @param endpoint The API endpoint to send the request to.
     * @return The response body as a string.
     */
    public String get(String endpoint) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(baseUrl + endpoint))
                .build();
        HttpResponse<String> response = httpClient.send(request, BodyHandlers.ofString());
        return response.body();
    }
}