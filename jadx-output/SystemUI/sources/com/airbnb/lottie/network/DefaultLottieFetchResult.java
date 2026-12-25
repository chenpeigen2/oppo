package com.airbnb.lottie.network;

import com.airbnb.lottie.utils.Logger;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultLottieFetchResult implements Closeable {
    public HttpURLConnection connection;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.connection.disconnect();
    }

    public final String error() throws IOException {
        if (this.connection.getResponseCode() / 100 == 2) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("Unable to fetch ");
            sb.append(this.connection.getURL());
            sb.append(". Failed with ");
            sb.append(this.connection.getResponseCode());
            sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.connection.getErrorStream()));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                        sb2.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } finally {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused2) {
                    }
                }
            }
            sb.append(sb2.toString());
            return sb.toString();
        } catch (IOException e) {
            Logger.warning("get error failed ", e);
            return e.getMessage();
        }
    }
}
