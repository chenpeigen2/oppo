package com.oplus.systemui.qs;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubDisplayQSController {
    private static final String ARG_IS_ADDED = "is_added";
    private static final String ARG_IS_SHOW = "is_show";
    private static final String METHOD_DISABLE_QS_WINDOW = "disableQSWindow";
    private static final String METHOD_ENABLE_QS_WINDOW = "enableQSWindow";
    private static final String METHOD_UPDATE_PREVENT_MODE = "updatePreventMode";
    public static final String SCENE_PASSWORD = "password";
    public static final String SCENE_SHUTDOWN = "shutdown";
    public static final String SCENE_VOLUME = "volume";
    private static final String TAG = "SubDisplayQSController";
    private static Handler bgHandler;
    public static final SubDisplayQSController INSTANCE = new SubDisplayQSController();
    public static final Uri QS_CONTROL_PROVIDER_URI = Uri.parse("content://com.oplus.secondaryhome.systemui.SecondaryHomeQSProvider");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.SubDisplayQSController$setQsWindowDisable$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ boolean $isDisable;
        public /* synthetic */ String $scene;

        @Override // java.lang.Runnable
        public final void run() {
            SubDisplayQSController subDisplayQSController = SubDisplayQSController.INSTANCE;
            Context context = this.$context;
            boolean z = this.$isDisable;
            String str = this.$scene;
            subDisplayQSController.getClass();
            Log.i(SubDisplayQSController.TAG, "setQSStateFromProvider, isDisable: " + z);
            try {
                context.getContentResolver().call(SubDisplayQSController.QS_CONTROL_PROVIDER_URI, z ? SubDisplayQSController.METHOD_DISABLE_QS_WINDOW : SubDisplayQSController.METHOD_ENABLE_QS_WINDOW, str, (Bundle) null);
            } catch (IllegalArgumentException unused) {
                Log.e(SubDisplayQSController.TAG, "setQSStateFromProvider, IllegalArgumentException!!!");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.SubDisplayQSController$updatePreventMode$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC22011 implements Runnable {
        public /* synthetic */ boolean $isAdded;
        public /* synthetic */ boolean $isShow;
        public /* synthetic */ Context $userContext;

        @Override // java.lang.Runnable
        public final void run() {
            SubDisplayQSController subDisplayQSController = SubDisplayQSController.INSTANCE;
            Context context = this.$userContext;
            boolean z = this.$isAdded;
            boolean z2 = this.$isShow;
            subDisplayQSController.getClass();
            Integer numValueOf = context != null ? Integer.valueOf(context.getUserId()) : null;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updatePreventModeFromProvider, isDisable: ", ", isShow: ", ", userid: ", z, z2);
            sbM.append(numValueOf);
            KgdLogUtil.i(SubDisplayQSController.TAG, sbM.toString());
            ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
            try {
                Bundle bundle = new Bundle();
                bundle.putBoolean(SubDisplayQSController.ARG_IS_ADDED, z);
                bundle.putBoolean(SubDisplayQSController.ARG_IS_SHOW, z2);
                if (contentResolver != null) {
                    contentResolver.call(SubDisplayQSController.QS_CONTROL_PROVIDER_URI, SubDisplayQSController.METHOD_UPDATE_PREVENT_MODE, (String) null, bundle);
                }
            } catch (IllegalArgumentException unused) {
                KgdLogUtil.e(SubDisplayQSController.TAG, "setQSStateFromProvider, IllegalArgumentException!!!");
            }
        }
    }

    public final void setQsWindowDisable(Context context, boolean z, String str) {
        if (context == null) {
            return;
        }
        if (bgHandler == null) {
            bgHandler = new Handler((Looper) Dependency.sDependency.getDependencyInner(Dependency.BG_LOOPER));
        }
        Handler handler = bgHandler;
        if (handler != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$context = context;
            anonymousClass1.$isDisable = z;
            anonymousClass1.$scene = str;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
        }
    }

    public final void updatePreventMode(Context context, boolean z, boolean z2) {
        if (context == null) {
            return;
        }
        if (bgHandler == null) {
            bgHandler = new Handler((Looper) Dependency.sDependency.getDependencyInner(Dependency.BG_LOOPER));
        }
        Context contextCreateContextAsUser = context.createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 0);
        Handler handler = bgHandler;
        if (handler != null) {
            RunnableC22011 runnableC22011 = new RunnableC22011();
            runnableC22011.$userContext = contextCreateContextAsUser;
            runnableC22011.$isAdded = z;
            runnableC22011.$isShow = z2;
            VarHandle.storeStoreFence();
            handler.post(runnableC22011);
        }
    }
}
