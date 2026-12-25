package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.UserHandle;
import android.util.Log;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.SystemUIAppComponentFactoryBase;
import com.android.systemui.application.ContentProviderContextAvailableCallback;
import com.android.systemui.application.ContentProviderContextInitializer;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardRequestProvider extends ContentProvider implements ContentProviderContextInitializer {
    public static final Companion Companion = new Companion();
    private static final String KEYGUARD_RESULT = "keyguardResult";
    private static final int KEYGUARD_RESULT_CANCELED = 2;
    private static final int KEYGUARD_RESULT_ERROR = 0;
    private static final int KEYGUARD_RESULT_SUCCEEDED = 1;
    private static final String METHOD_DISMISS_WITH_TIP = "dismissWithTip";
    private static final String METHOD_QUERY_SELECTED_AFFORDANCE = "querySelectedAffordance";
    private static final String PARAM_FORMAT_ARGS = "formatArgs";
    private static final String PARAM_SELECTED_AFFORDANCE_BOTTOM_END = "bottom_end";
    private static final String PARAM_SELECTED_AFFORDANCE_BOTTOM_START = "bottom_start";
    private static final String PARAM_SELECTED_AFFORDANCE_KEY = "key";
    private static final String PARAM_SELECTED_AFFORDANCE_SLOTID = "slotId";
    private static final String PARAM_TYPE = "type";
    private static final String TAG = "OplusKeyguardRequestProvider";
    private ContentProviderContextAvailableCallback contextAvailableCallback;
    private CountDownLatch dismissCountDownLatch;
    private Integer keyguardResult;
    private final Lazy keyguardStateController$delegate = LazyKt__LazyJVMKt.lazy(new OplusKeyguardRequestProvider$$ExternalSyntheticLambda0());
    public OplusPictorialPromptController mPictorialControllerExImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    private final Bundle dismissWithTip(Integer num, String[] strArr) throws InterruptedException {
        OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx;
        KgdLogUtil.i(TAG, "[dismissWithTip] type = " + num + ", formatArgs = " + (strArr != null ? ArraysKt___ArraysKt.joinToString$default(strArr, null, null, null, 63) : null));
        this.keyguardResult = null;
        OplusKeyguardDependencyEx oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
        KeyguardViewMediator keyguardViewMediator = (oplusKeyguardDependencyEx == null || (oplusKeyguardViewMediatorEx = oplusKeyguardDependencyEx.getOplusKeyguardViewMediatorEx()) == null) ? null : oplusKeyguardViewMediatorEx.getKeyguardViewMediator();
        if (keyguardViewMediator != null) {
            this.dismissCountDownLatch = new CountDownLatch(1);
            Handler workHandler = SystemUIThreadUtil.getWorkHandler();
            OplusKeyguardRequestProvider$dismissWithTip$1$1 oplusKeyguardRequestProvider$dismissWithTip$1$1 = new OplusKeyguardRequestProvider$dismissWithTip$1$1();
            oplusKeyguardRequestProvider$dismissWithTip$1$1.this$0 = this;
            oplusKeyguardRequestProvider$dismissWithTip$1$1.$type = num;
            oplusKeyguardRequestProvider$dismissWithTip$1$1.$formatArgs = strArr;
            oplusKeyguardRequestProvider$dismissWithTip$1$1.$it = keyguardViewMediator;
            VarHandle.storeStoreFence();
            workHandler.post(oplusKeyguardRequestProvider$dismissWithTip$1$1);
            KgdLogUtil.i(TAG, "[dismissWithTip] wait keyguard result");
            CountDownLatch countDownLatch = this.dismissCountDownLatch;
            if (countDownLatch != null) {
                countDownLatch.await();
            }
        }
        KgdLogUtil.i(TAG, "[dismissWithTip] keyguard result = " + this.keyguardResult);
        Integer num2 = this.keyguardResult;
        if (num2 != null) {
            return CommunalWidgetHost$$ExternalSyntheticOutline0.m(num2.intValue(), KEYGUARD_RESULT);
        }
        return null;
    }

    private final KeyguardStateController getKeyguardStateController() {
        return (KeyguardStateController) this.keyguardStateController$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KeyguardStateController keyguardStateController_delegate$lambda$0() {
        return (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
    }

    private final Bundle querySelectedAffordance(String str) {
        KgdLogUtil.i(TAG, "[querySelectedAffordance] slotId = " + str);
        if (Intrinsics.areEqual(str, PARAM_SELECTED_AFFORDANCE_BOTTOM_START)) {
            Bundle bundle = new Bundle();
            bundle.putString("key", AffordanceSqlHelper.Companion.getInstance().queryStartSelection(getContext()));
            return bundle;
        }
        if (!Intrinsics.areEqual(str, PARAM_SELECTED_AFFORDANCE_BOTTOM_END)) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("key", AffordanceSqlHelper.Companion.getInstance().queryEndSelection(getContext()));
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        if (Intrinsics.areEqual(Process.myUserHandle(), UserHandle.SYSTEM)) {
            try {
                ContentProviderContextAvailableCallback contentProviderContextAvailableCallback = this.contextAvailableCallback;
                if (contentProviderContextAvailableCallback == null) {
                    contentProviderContextAvailableCallback = null;
                }
                if (context == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                ((SystemUIAppComponentFactoryBase.C11771) contentProviderContextAvailableCallback).onContextAvailable(context);
            } catch (RuntimeException e) {
                KgdLogUtil.e(TAG, "attachInfo runtimeException:" + e);
            } catch (Exception e2) {
                KgdLogUtil.e(TAG, "attachInfo exception:" + e2);
            }
        }
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        CountDownLatch countDownLatch = this.dismissCountDownLatch;
        if (countDownLatch != null) {
            KeyguardStateController keyguardStateController = getKeyguardStateController();
            boolean z = false;
            if (keyguardStateController != null && !((KeyguardStateControllerImpl) keyguardStateController).mPrimaryBouncerShowing) {
                z = true;
            }
            if (countDownLatch.getCount() > 0 && z) {
                KgdLogUtil.i(TAG, "Bouncer is not showing and latch count is " + countDownLatch.getCount() + ", need to cancel");
                this.keyguardResult = 2;
                countDownLatch.countDown();
            }
        }
        synchronized (OplusKeyguardRequestProvider.class) {
            try {
                if (Intrinsics.areEqual(str, METHOD_DISMISS_WITH_TIP)) {
                    return dismissWithTip(bundle != null ? Integer.valueOf(bundle.getInt("type")) : null, bundle != null ? bundle.getStringArray(PARAM_FORMAT_ARGS) : null);
                }
                if (Intrinsics.areEqual(str, METHOD_QUERY_SELECTED_AFFORDANCE)) {
                    return querySelectedAffordance(bundle != null ? bundle.getString(PARAM_SELECTED_AFFORDANCE_SLOTID) : null);
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusKeyguardRequestProvider-->".concat("[call] unknown method: " + str));
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public final OplusPictorialPromptController getMPictorialControllerExImpl() {
        OplusPictorialPromptController oplusPictorialPromptController = this.mPictorialControllerExImpl;
        if (oplusPictorialPromptController != null) {
            return oplusPictorialPromptController;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        KgdLogUtil.i(TAG, "OplusKeyguardRequestProvider oncreate");
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // com.android.systemui.application.ContentProviderContextInitializer
    public void setContextAvailableCallback(ContentProviderContextAvailableCallback contentProviderContextAvailableCallback) {
        this.contextAvailableCallback = contentProviderContextAvailableCallback;
    }

    public final void setMPictorialControllerExImpl(OplusPictorialPromptController oplusPictorialPromptController) {
        this.mPictorialControllerExImpl = oplusPictorialPromptController;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
