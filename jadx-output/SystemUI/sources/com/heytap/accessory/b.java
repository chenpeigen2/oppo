package com.heytap.accessory;

import android.content.Context;
import com.heytap.accessory.bean.GeneralException;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.utils.ResourceParserException;
import com.heytap.accessory.utils.ServiceXmlReader;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class b {
    public final Context a;
    public CallableC0650b b;
    public FutureTask c;
    public boolean d;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.b$b, reason: collision with other inner class name */
    public final class CallableC0650b implements Callable {
        public /* synthetic */ b a;

        @Override // java.util.concurrent.Callable
        public final Object call() throws Exception {
            BaseAdapter defaultAdapter = BaseAdapter.getDefaultAdapter(this.a.a);
            defaultAdapter.bindToFramework();
            try {
                byte[][] xml = ServiceXmlReader.getInstance(this.a.a).readXml(this.a.a.getPackageName());
                if (xml == null) {
                    SdkLog.e(HangViewsConstants.JSON_ITEM_BLACK, "xmlArray is null");
                    return null;
                }
                SdkLog.i(HangViewsConstants.JSON_ITEM_BLACK, "xmlArray.length=" + xml.length);
                int i = 0;
                boolean z = false;
                while (i < xml.length) {
                    try {
                        try {
                            defaultAdapter.registerServices(xml[i]);
                            SdkLog.i(HangViewsConstants.JSON_ITEM_BLACK, "Services Registered successfully!");
                            z = i == xml.length - 1;
                            synchronized (this.a) {
                                if (z) {
                                    try {
                                        this.a.d = false;
                                    } finally {
                                    }
                                }
                            }
                            i++;
                        } catch (GeneralException e) {
                            SdkLog.e(HangViewsConstants.JSON_ITEM_BLACK, "Registration failed!", e);
                            throw e;
                        }
                    } catch (Throwable th) {
                        synchronized (this.a) {
                            if (z) {
                                try {
                                    this.a.d = false;
                                } finally {
                                }
                            }
                            throw th;
                        }
                    }
                }
                return null;
            } catch (ResourceParserException e2) {
                SdkLog.e(HangViewsConstants.JSON_ITEM_BLACK, e2);
                throw new Exception(e2);
            }
        }
    }

    public b(Context context) {
        if (context != null) {
            this.a = context;
        } else {
            Path$$ExternalSyntheticBUOutline0.m("Invalid context:null");
            throw null;
        }
    }

    public final synchronized Future b() {
        FutureTask futureTask;
        if (this.b != null || this.c != null) {
            throw new IllegalStateException("RegistrationTask instance cannot be reused");
        }
        CallableC0650b callableC0650b = new CallableC0650b();
        callableC0650b.a = this;
        VarHandle.storeStoreFence();
        this.b = callableC0650b;
        futureTask = new FutureTask(this.b);
        this.c = futureTask;
        return futureTask;
    }

    public final synchronized void c() {
        if (this.b == null || this.c == null) {
            throw new IllegalStateException("Prepare not called");
        }
        if (this.d) {
            SdkLog.e(HangViewsConstants.JSON_ITEM_BLACK, "Registration task has already started");
            throw new IllegalStateException("Registration task is already running!");
        }
        new Thread(this.c, "RegistrationThread").start();
        this.d = true;
    }
}
