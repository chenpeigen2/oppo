package com.oplus.pantaconnect.sdk.ipc;

import android.os.Bundle;
import carambola.cherry;
import com.oplus.pantaconnect.sdk.RequestScope;
import com.oplus.pantaconnect.sdk.carambola;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AppIpc {
    private static final String KEY_BINDER = "call_process_binder";
    private static final String KEY_IS_ASYNC = "is-async";
    private static final String KEY_IS_BUNDLE_RESPONSE = "bundle_response";
    private static final String KEY_PROCESS_BUNDLE = "data_bundle";
    private static final String KEY_SCOPE = "scope";
    private static final SdkLogger logger = SdkLogger.Companion.getDefault$default(SdkLogger.Companion, "AppIpc", null, 2, null);

    public static final void remoteRequest(RequestScope requestScope, String str, String str2, byte[] bArr, final Function1 function1) {
        ServiceConnectivity serviceConnectivityCreate = ServiceConnectivity.Companion.create();
        cherry ipcInterface = serviceConnectivityCreate.getIpcInterface();
        SdkLogger sdkLogger = logger;
        StringBuilder sbCarambola = carambola.carambola("remote request ---async---. ");
        sbCarambola.append(ipcInterface != null);
        sdkLogger.info(sbCarambola.toString());
        if (ipcInterface != null) {
            Bundle bundle = new Bundle();
            bundle.putString(KEY_SCOPE, requestScope.getScopeName());
            bundle.putBoolean(KEY_IS_ASYNC, true);
            bundle.putBinder(KEY_BINDER, serviceConnectivityCreate.getIpcCallback(str, new Function2() { // from class: com.oplus.pantaconnect.sdk.ipc.AppIpc$remoteRequest$1$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Boolean invoke(byte[] bArr2, Bundle bundle2) {
                    return (Boolean) function1.invoke(bArr2);
                }
            }).asBinder());
            ipcInterface.carambola(str, str2, bArr, bundle);
        }
    }

    public static /* synthetic */ byte[] remoteRequest$default(RequestScope requestScope, String str, String str2, byte[] bArr, int i, Object obj) {
        if ((i & 1) != 0) {
            requestScope = RequestScope.CONNECTION;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            bArr = new byte[0];
        }
        return remoteRequest(requestScope, str, str2, bArr);
    }

    public static final void remoteRequestBundle(RequestScope requestScope, String str, String str2, byte[] bArr, Bundle bundle, final Function1 function1) {
        ServiceConnectivity serviceConnectivityCreate = ServiceConnectivity.Companion.create();
        cherry ipcInterface = serviceConnectivityCreate.getIpcInterface();
        SdkLogger sdkLogger = logger;
        StringBuilder sbCarambola = carambola.carambola("remote request with bundle ---async---. ");
        sbCarambola.append(ipcInterface != null);
        sdkLogger.info(sbCarambola.toString());
        if (ipcInterface != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString(KEY_SCOPE, requestScope.getScopeName());
            bundle2.putBoolean(KEY_IS_ASYNC, true);
            bundle2.putBundle(KEY_PROCESS_BUNDLE, bundle);
            bundle2.putBinder(KEY_BINDER, serviceConnectivityCreate.getIpcCallback(str, new Function2() { // from class: com.oplus.pantaconnect.sdk.ipc.AppIpc$remoteRequestBundle$1$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Boolean invoke(byte[] bArr2, Bundle bundle3) {
                    return (Boolean) function1.invoke(bArr2);
                }
            }).asBinder());
            ipcInterface.carambola(str, str2, bArr, bundle2);
        }
    }

    public static /* synthetic */ void remoteRequestBundle$default(RequestScope requestScope, String str, String str2, byte[] bArr, Bundle bundle, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            requestScope = RequestScope.CONNECTION;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            bArr = new byte[0];
        }
        RequestScope requestScope2 = requestScope;
        remoteRequestBundle(requestScope2, str, str2, bArr, bundle, function1);
    }

    public static final void remoteRequestWithBundleResponse(RequestScope requestScope, String str, String str2, byte[] bArr, final Function2 function2) {
        ServiceConnectivity serviceConnectivityCreate = ServiceConnectivity.Companion.create();
        cherry ipcInterface = serviceConnectivityCreate.getIpcInterface();
        SdkLogger sdkLogger = logger;
        StringBuilder sbCarambola = carambola.carambola("bundle remote request ---async---. ");
        sbCarambola.append(ipcInterface != null);
        sdkLogger.info(sbCarambola.toString());
        if (ipcInterface != null) {
            Bundle bundle = new Bundle();
            bundle.putString(KEY_SCOPE, requestScope.getScopeName());
            bundle.putBoolean(KEY_IS_ASYNC, true);
            bundle.putBoolean(KEY_IS_BUNDLE_RESPONSE, true);
            bundle.putBinder(KEY_BINDER, serviceConnectivityCreate.getIpcCallback(str, new Function2() { // from class: com.oplus.pantaconnect.sdk.ipc.AppIpc$remoteRequestWithBundleResponse$1$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Boolean invoke(byte[] bArr2, Bundle bundle2) {
                    function2.invoke(bArr2, bundle2);
                    return Boolean.TRUE;
                }
            }).asBinder());
            ipcInterface.carambola(str, str2, bArr, bundle);
        }
    }

    public static /* synthetic */ void remoteRequestWithBundleResponse$default(RequestScope requestScope, String str, String str2, byte[] bArr, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            requestScope = RequestScope.CONNECTION;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            bArr = new byte[0];
        }
        remoteRequestWithBundleResponse(requestScope, str, str2, bArr, function2);
    }

    public static /* synthetic */ void remoteRequest$default(RequestScope requestScope, String str, String str2, byte[] bArr, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            requestScope = RequestScope.CONNECTION;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            bArr = new byte[0];
        }
        remoteRequest(requestScope, str, str2, bArr, function1);
    }

    public static final byte[] remoteRequest(RequestScope requestScope, String str, String str2, byte[] bArr) {
        cherry ipcInterface = ServiceConnectivity.Companion.create().getIpcInterface();
        SdkLogger sdkLogger = logger;
        StringBuilder sbCarambola = carambola.carambola("remote request. ");
        sbCarambola.append(ipcInterface != null);
        sdkLogger.info(sbCarambola.toString());
        if (ipcInterface != null) {
            Bundle bundle = new Bundle();
            bundle.putString(KEY_SCOPE, requestScope.getScopeName());
            bundle.putBoolean(KEY_IS_ASYNC, false);
            byte[] bArrCarambola = ipcInterface.carambola(str, str2, bArr, bundle);
            if (bArrCarambola != null) {
                return bArrCarambola;
            }
        }
        return new byte[0];
    }
}
