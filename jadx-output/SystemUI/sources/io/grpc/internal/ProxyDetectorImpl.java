package io.grpc.internal;

import com.google.common.base.Supplier;
import io.grpc.HttpConnectProxiedSocketAddress;
import io.grpc.ProxiedSocketAddress;
import io.grpc.ProxyDetector;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ProxyDetectorImpl implements ProxyDetector {
    public AnonymousClass1 authenticationProvider;
    public InetSocketAddress overrideProxyAddress;
    public Supplier proxySelector;
    public static final Logger log = Logger.getLogger(ProxyDetectorImpl.class.getName());
    public static final AnonymousClass1 DEFAULT_AUTHENTICATOR = new AnonymousClass1();
    public static final AnonymousClass2 DEFAULT_PROXY_SELECTOR = new AnonymousClass2();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.ProxyDetectorImpl$1, reason: invalid class name */
    public final class AnonymousClass1 {
    }

    @Override // io.grpc.ProxyDetector
    public final ProxiedSocketAddress proxyFor(SocketAddress socketAddress) {
        URL url;
        if (socketAddress != null) {
            InetSocketAddress inetSocketAddress = this.overrideProxyAddress;
            if (inetSocketAddress != null) {
                int i = HttpConnectProxiedSocketAddress.$r8$clinit;
                HttpConnectProxiedSocketAddress.Builder targetAddress = new HttpConnectProxiedSocketAddress.Builder().setProxyAddress(inetSocketAddress).setTargetAddress((InetSocketAddress) socketAddress);
                targetAddress.getClass();
                return new HttpConnectProxiedSocketAddress(targetAddress.proxyAddress, targetAddress.targetAddress, targetAddress.username, targetAddress.password);
            }
            InetSocketAddress inetSocketAddress2 = (InetSocketAddress) socketAddress;
            try {
                try {
                    URI uri = new URI("https", null, GrpcUtil.getHost(inetSocketAddress2), inetSocketAddress2.getPort(), null, null, null);
                    ProxySelector proxySelector = (ProxySelector) this.proxySelector.get();
                    if (proxySelector == null) {
                        log.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                        return null;
                    }
                    List<Proxy> listSelect = proxySelector.select(uri);
                    if (listSelect.size() > 1) {
                        log.warning("More than 1 proxy detected, gRPC will select the first one");
                    }
                    Proxy proxy = listSelect.get(0);
                    if (proxy.type() != Proxy.Type.DIRECT) {
                        InetSocketAddress inetSocketAddress3 = (InetSocketAddress) proxy.address();
                        AnonymousClass1 anonymousClass1 = this.authenticationProvider;
                        String host = GrpcUtil.getHost(inetSocketAddress3);
                        InetAddress address = inetSocketAddress3.getAddress();
                        int port = inetSocketAddress3.getPort();
                        anonymousClass1.getClass();
                        try {
                            url = new URL("https", host, port, "");
                        } catch (MalformedURLException unused) {
                            log.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", host});
                            url = null;
                        }
                        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(host, address, port, "https", "", null, url, Authenticator.RequestorType.PROXY);
                        if (inetSocketAddress3.isUnresolved()) {
                            inetSocketAddress3 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress3.getHostName()), inetSocketAddress3.getPort());
                        }
                        int i2 = HttpConnectProxiedSocketAddress.$r8$clinit;
                        HttpConnectProxiedSocketAddress.Builder proxyAddress = new HttpConnectProxiedSocketAddress.Builder().setTargetAddress(inetSocketAddress2).setProxyAddress(inetSocketAddress3);
                        if (passwordAuthenticationRequestPasswordAuthentication == null) {
                            proxyAddress.getClass();
                            return new HttpConnectProxiedSocketAddress(proxyAddress.proxyAddress, proxyAddress.targetAddress, proxyAddress.username, proxyAddress.password);
                        }
                        HttpConnectProxiedSocketAddress.Builder password = proxyAddress.setUsername(passwordAuthenticationRequestPasswordAuthentication.getUserName()).setPassword(passwordAuthenticationRequestPasswordAuthentication.getPassword() != null ? new String(passwordAuthenticationRequestPasswordAuthentication.getPassword()) : null);
                        password.getClass();
                        return new HttpConnectProxiedSocketAddress(password.proxyAddress, password.targetAddress, password.username, password.password);
                    }
                } catch (URISyntaxException e) {
                    log.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e);
                    return null;
                }
            } catch (Throwable th) {
                log.log(Level.WARNING, "Failed to get host for proxy lookup, proceeding without proxy", th);
                return null;
            }
        }
        return null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.ProxyDetectorImpl$2, reason: invalid class name */
    public final class AnonymousClass2 implements Supplier {
        @Override // com.google.common.base.Supplier
        public ProxySelector get() {
            return ProxySelector.getDefault();
        }
    }
}
