package com.innopeaktech.olivelink.server;

import android.content.Context;
import android.graphics.Color;
import com.innopeaktech.olivelink.server.OliveLink;
import com.innopeaktech.olivelink.server.OliveLinkProperty;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.UUID;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OliveLinkServer implements OliveLink.Server {
    private long handle_;
    private ArrayList<Listener> listeners_;
    private String name_;

    public OliveLinkServer(String str, Context context, UUID uuid, String str2, String str3) throws IOException {
        this.listeners_ = new ArrayList<>();
        this.name_ = "";
        this.handle_ = NativeLib.INSTANCE.createServer(str, uuid, readAssetFile(context, "server.crt"), str2, context.getCacheDir().getAbsolutePath(), readAssetFile(context, str3));
    }

    private final String queryIpAddress() throws SocketException {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return "no-internet-permission";
            }
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && inetAddressNextElement.getAddress().length == 4) {
                        String hostAddress = inetAddressNextElement.getHostAddress();
                        hostAddress.getClass();
                        return hostAddress;
                    }
                }
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public OliveLink.Color createColor(String str, Color color, String str2) {
        return new OliveLinkProperty.OliveLinkColor(this, null, str, color.red(), color.green(), color.blue(), color.alpha(), str2);
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public OliveLink.Condition createCondition(String str, boolean z, String str2) {
        return new OliveLinkProperty.Condition(this, null, str, z, str2);
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public OliveLink.CubicBezier createCubicBezier(String str, float f, float f2, float f3, float f4, String str2) {
        return new OliveLinkProperty.CubicBezier(this, null, str, f, f2, f3, f4, 0.0f, 1.0f, str2);
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public <T extends Number> OliveLink.FixedSizeVector<T> createFixedSizeVector(String str, T[] tArr, String str2) {
        return new OliveLinkProperty.FixedSizeVector(this, null, str, tArr, null, null, null, str2);
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public <T extends Number> OliveLink.Scalar<T> createScalar(String str, T t, String str2) {
        return new OliveLinkProperty.Scalar(this, null, str, t, null, null, null, str2);
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public <T extends Enum<T>> OliveLink.Selector<T> createSelector(String str, T t, String str2) {
        return new OliveLinkProperty.Selector(this, null, str, t, str2);
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public void discard() {
        NativeLib.INSTANCE.destroyServer(this.handle_);
        this.handle_ = 0L;
    }

    public final void finalize() {
        discard();
    }

    public final long getHandle_() {
        return this.handle_;
    }

    public final ArrayList<Listener> getListeners_() {
        return this.listeners_;
    }

    public final String getName_() {
        return this.name_;
    }

    public final long handle() {
        return this.handle_;
    }

    public final void onPropertyValueChanged(OliveLink.Property property) {
        ArrayList<Listener> arrayList = this.listeners_;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Listener listener = arrayList.get(i);
            i++;
            Listener listener2 = listener;
            listener2.getCallback().onValueChanged(listener2.getContext(), property);
        }
    }

    public final String readAssetFile(Context context, String str) throws IOException {
        if (str.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        sb.append('\n');
                    } finally {
                    }
                }
                CloseableKt.closeFinally(bufferedReader, null);
                CloseableKt.closeFinally(inputStreamOpen, null);
            } finally {
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public OliveLink.Server registerChangeListener(Object obj, OliveLink.ValueChangeListener valueChangeListener) {
        this.listeners_.add(new Listener(obj, valueChangeListener));
        return this;
    }

    public final void setHandle_(long j) {
        this.handle_ = j;
    }

    public final void setListeners_(ArrayList<Listener> arrayList) {
        this.listeners_ = arrayList;
    }

    public final void setName_(String str) {
        this.name_ = str;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Listener {
        private final OliveLink.ValueChangeListener callback;
        private final Object context;

        public /* synthetic */ Listener(Object obj, OliveLink.ValueChangeListener valueChangeListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : obj, valueChangeListener);
        }

        public final OliveLink.ValueChangeListener getCallback() {
            return this.callback;
        }

        public final Object getContext() {
            return this.context;
        }

        public Listener(Object obj, OliveLink.ValueChangeListener valueChangeListener) {
            this.context = obj;
            this.callback = valueChangeListener;
        }
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public <T extends Number> OliveLink.FixedSizeVector<T> createFixedSizeVector(String str, T[] tArr, T t, T t2, String str2) {
        return new OliveLinkProperty.FixedSizeVector(this, null, str, tArr, t, t2, null, str2);
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public <T extends Number> OliveLink.Scalar<T> createScalar(String str, T t, T t2, T t3, String str2) {
        return new OliveLinkProperty.Scalar(this, null, str, t, t2, t3, null, str2);
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public <T extends Number> OliveLink.FixedSizeVector<T> createFixedSizeVector(String str, T[] tArr, T t, T t2, T t3, String str2) {
        return new OliveLinkProperty.FixedSizeVector(this, null, str, tArr, t, t2, t3, str2);
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public <T extends Number> OliveLink.Scalar<T> createScalar(String str, T t, T t2, T t3, T t4, String str2) {
        return new OliveLinkProperty.Scalar(this, null, str, t, t2, t3, t4, str2);
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public OliveLink.Color createColor(String str, float f, float f2, float f3, float f4, String str2) {
        return new OliveLinkProperty.OliveLinkColor(this, null, str, f, f2, f3, f4, str2);
    }

    @Override // com.innopeaktech.olivelink.server.OliveLink.Server
    public OliveLink.Color createColor(String str, String str2) {
        return new OliveLinkProperty.OliveLinkColor(this, null, str, 0.0f, 0.0f, 0.0f, 1.0f, str2);
    }

    public OliveLinkServer(String str, Context context, UUID uuid, String str2) {
        this(str, context, uuid, str2, null, 16, null);
    }

    public /* synthetic */ OliveLinkServer(String str, Context context, UUID uuid, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, context, uuid, str2, (i & 16) != 0 ? "" : str3);
    }
}
