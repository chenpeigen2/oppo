package com.verizon.loginenginesvc.clientsdk.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.systemui.qs.utils.QsOperatorUtils;
import com.verizon.loginenginesvc.ILoginEngineService;
import com.verizon.loginenginesvc.IResponseCallback;
import com.verizon.loginenginesvc.clientsdk.MhsAuthorizedClient;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class LoginSvcClient {
    public final AnonymousClass3 mBindTimeoutRunnable;
    public final AnonymousClass1 mConnection;
    public final Context mContext;
    public final Handler mHandler;
    public final IResponseCallback.Stub mSvcCallback;
    public Integer mTargetSubscriptionId;
    public final AnonymousClass3 mTimeoutRunnable;
    public ILoginEngineService mService = null;
    public boolean mInProgress = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.verizon.loginenginesvc.clientsdk.internal.LoginSvcClient$1, reason: invalid class name */
    public final class AnonymousClass1 implements ServiceConnection {
        public /* synthetic */ LoginSvcClient this$0;

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            LoginSvcClient loginSvcClient = this.this$0;
            loginSvcClient.cleanup();
            loginSvcClient.postError("binding died", null);
        }

        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
            LoginSvcClient loginSvcClient = this.this$0;
            loginSvcClient.cleanup();
            loginSvcClient.postError("null binding", null);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            LoginSvcClient loginSvcClient = this.this$0;
            loginSvcClient.mHandler.removeCallbacks(loginSvcClient.mBindTimeoutRunnable);
            this.this$0.mService = ILoginEngineService.Stub.asInterface(iBinder);
            LoginSvcClient loginSvcClient2 = this.this$0;
            synchronized (loginSvcClient2) {
                try {
                    loginSvcClient2.mService.request(loginSvcClient2.serializeRequest(), loginSvcClient2.mSvcCallback);
                } catch (RemoteException unused) {
                } catch (RuntimeException e) {
                    loginSvcClient2.postError("runtime exception performing query: " + e.getMessage(), e);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            LoginSvcClient loginSvcClient = this.this$0;
            loginSvcClient.cleanup();
            loginSvcClient.postError("service disconnected", null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.verizon.loginenginesvc.clientsdk.internal.LoginSvcClient$3, reason: invalid class name */
    public final class AnonymousClass3 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LoginSvcClient this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.cleanup();
                    ((MhsAuthorizedClient) this.this$0).mCallback.onTimeout();
                    break;
                default:
                    this.this$0.cleanup();
                    ((MhsAuthorizedClient) this.this$0).mCallback.onTimeout();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.verizon.loginenginesvc.clientsdk.internal.LoginSvcClient$5, reason: invalid class name */
    public final class AnonymousClass5 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LoginSvcClient this$0;
        public /* synthetic */ Object val$jobj;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    LoginSvcClient loginSvcClient = this.this$0;
                    JSONObject jSONObject = (JSONObject) this.val$jobj;
                    QsOperatorUtils.MhsAuthorizedClientCallback mhsAuthorizedClientCallback = ((MhsAuthorizedClient) loginSvcClient).mCallback;
                    int iOptInt = jSONObject.optInt("result-code", -99);
                    String strOptString = jSONObject.optString(Constants.KEY_MESSAGE);
                    boolean zOptBoolean = jSONObject.optBoolean("mobile-hotspot-authorized", false);
                    if (iOptInt == 0) {
                        if (!jSONObject.has("mobile-hotspot-authorized")) {
                            mhsAuthorizedClientCallback.onError(100, "missing mobile hotspot status");
                            break;
                        } else {
                            mhsAuthorizedClientCallback.onSuccess(zOptBoolean);
                            break;
                        }
                    } else {
                        mhsAuthorizedClientCallback.onError(iOptInt, strOptString);
                        break;
                    }
                default:
                    LoginSvcClient loginSvcClient2 = this.this$0;
                    ((MhsAuthorizedClient) loginSvcClient2).mCallback.onError(100, (String) this.val$jobj);
                    break;
            }
        }
    }

    public LoginSvcClient(Context context, Integer num, Looper looper) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConnection = anonymousClass1;
        this.mSvcCallback = new IResponseCallback.Stub() { // from class: com.verizon.loginenginesvc.clientsdk.internal.LoginSvcClient.2
            @Override // com.verizon.loginenginesvc.IResponseCallback
            public void onResponse(String str) {
                LoginSvcClient loginSvcClient = LoginSvcClient.this;
                synchronized (loginSvcClient) {
                    loginSvcClient.cleanup();
                    try {
                        JSONObject jSONObjectDeserializeResponse = LoginSvcClient.deserializeResponse(str);
                        Handler handler = loginSvcClient.mHandler;
                        AnonymousClass5 anonymousClass5 = new AnonymousClass5(0);
                        anonymousClass5.this$0 = loginSvcClient;
                        anonymousClass5.val$jobj = jSONObjectDeserializeResponse;
                        VarHandle.storeStoreFence();
                        handler.post(anonymousClass5);
                    } catch (IllegalArgumentException | JSONException e) {
                        loginSvcClient.postError("error processing response: " + e.getMessage(), e);
                    }
                }
            }
        };
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBindTimeoutRunnable = anonymousClass3;
        AnonymousClass3 anonymousClass32 = new AnonymousClass3(1);
        anonymousClass32.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTimeoutRunnable = anonymousClass32;
        this.mContext = context;
        this.mTargetSubscriptionId = num;
        this.mHandler = new Handler(looper == null ? context.getMainLooper() : looper);
    }

    public static JSONObject deserializeResponse(String str) {
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("result-code")) {
            return jSONObject;
        }
        Path$$ExternalSyntheticBUOutline0.m("missing response parameter: 'result-code'");
        return null;
    }

    public abstract JSONObject buildJsonRequest();

    public final synchronized void cleanup() {
        try {
            this.mHandler.removeCallbacks(this.mBindTimeoutRunnable);
            this.mHandler.removeCallbacks(this.mTimeoutRunnable);
            if (this.mService != null) {
                this.mContext.unbindService(this.mConnection);
                this.mService = null;
            }
            this.mInProgress = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract String getOperationName();

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.content.ComponentName getServiceComponentName() throws android.content.pm.PackageManager.NameNotFoundException, java.io.IOException {
        /*
            r11 = this;
            android.content.Context r11 = r11.mContext
            android.content.ComponentName[] r0 = com.verizon.loginenginesvc.clientsdk.internal.Settings.SVC_COMPONENTS
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L7:
            if (r3 >= r1) goto L5b
            r4 = r0[r3]
            if (r4 != 0) goto Lf
        Ld:
            r5 = r2
            goto L55
        Lf:
            android.content.pm.PackageManager r5 = r11.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            java.lang.String r6 = r4.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            r7 = 68
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r6, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            if (r5 == 0) goto Ld
            android.content.pm.ServiceInfo[] r6 = r5.services     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            if (r6 != 0) goto L24
            goto Ld
        L24:
            android.content.pm.Signature[] r6 = r5.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            int r7 = r6.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            r8 = r2
        L28:
            if (r8 >= r7) goto Ld
            r9 = r6[r8]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            java.lang.String r9 = com.verizon.loginenginesvc.clientsdk.internal.Settings.getCertFingerprint(r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            if (r9 == 0) goto L52
            java.util.List r10 = com.verizon.loginenginesvc.clientsdk.internal.Settings.ALLOWED_SVC_CERTS     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            boolean r9 = r10.contains(r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            if (r9 == 0) goto L52
            android.content.pm.ServiceInfo[] r5 = r5.services     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            int r6 = r5.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            r7 = r2
        L3e:
            if (r7 >= r6) goto Ld
            r8 = r5[r7]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            java.lang.String r9 = "com.verizon.loginenginesvc.LoginEngineService"
            java.lang.String r10 = r8.name     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            boolean r9 = r9.equals(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            if (r9 == 0) goto L4f
            boolean r5 = r8.enabled     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld
            goto L55
        L4f:
            int r7 = r7 + 1
            goto L3e
        L52:
            int r8 = r8 + 1
            goto L28
        L55:
            if (r5 == 0) goto L58
            goto L5c
        L58:
            int r3 = r3 + 1
            goto L7
        L5b:
            r4 = 0
        L5c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.verizon.loginenginesvc.clientsdk.internal.LoginSvcClient.getServiceComponentName():android.content.ComponentName");
    }

    public final synchronized void performBind(ComponentName componentName) {
        Intent intent = new Intent();
        intent.setComponent(componentName);
        intent.setAction(ILoginEngineService.class.getName());
        this.mContext.bindService(intent, this.mConnection, 1);
        this.mHandler.postDelayed(this.mBindTimeoutRunnable, 2000L);
    }

    public final void postError(String str, Throwable th) {
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(1);
        anonymousClass5.this$0 = this;
        anonymousClass5.val$jobj = str;
        VarHandle.storeStoreFence();
        this.mHandler.post(anonymousClass5);
    }

    public final String serializeRequest() {
        try {
            return buildJsonRequest().toString(2);
        } catch (JSONException e) {
            throw new IllegalArgumentException("error serializing request to JSON", e);
        }
    }

    public void setTargetSubscriptionId(Integer num) {
        this.mTargetSubscriptionId = num;
    }
}
