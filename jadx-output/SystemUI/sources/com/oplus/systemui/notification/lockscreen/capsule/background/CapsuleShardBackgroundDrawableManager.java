package com.oplus.systemui.notification.lockscreen.capsule.background;

import android.content.Context;
import android.util.Log;
import android.util.Pools;
import android.view.View;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.notification.base.radius.SmoothRoundEx;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.lockscreen.config.CapsuleConfig;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleShardBackgroundDrawableManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "CapsuleShardBackground";
    public final ViewBlurManager viewBlurManager = (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
    private final Pools.SimplePool<ViewBlurProxy> proxyCachePools = new Pools.SimplePool<>(2);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public final void initManager(Context context, View view, View view2) {
        if (!ScrimUtil.isMiddleOrHighAnimLevel(context, false)) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "initManager:unSupport", null, 8);
            return;
        }
        releaseSharedProxy(requireBlurProxyForView(view));
        releaseSharedProxy(requireBlurProxyForView(view2));
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "initManager:hostView1=" + view + ", hostView2=" + view2, null, 8);
    }

    public final void releaseSharedProxy(ViewBlurProxy viewBlurProxy) {
        if (viewBlurProxy == null) {
            return;
        }
        try {
            Result.m10817constructorimpl(Boolean.valueOf(this.proxyCachePools.release(viewBlurProxy)));
        } catch (Throwable th) {
            Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final ViewBlurProxy requestSharedProxy() {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl((ViewBlurProxy) this.proxyCachePools.acquire());
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        ViewBlurProxy viewBlurProxy = (ViewBlurProxy) objM10817constructorimpl;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CapsuleShardBackground-->".concat("requestSharedProxy: " + viewBlurProxy));
        }
        return viewBlurProxy;
    }

    public final ViewBlurProxy requireBlurProxyForView(View view) {
        ViewBlurProxy viewBlurProxyRequireBlurProxyForView = this.viewBlurManager.requireBlurProxyForView(view, ViewBlurManager.CardType.CAPSULE);
        BlurConfig blurConfig = viewBlurProxyRequireBlurProxyForView.getBlurConfig();
        CapsuleConfig capsuleConfig = CapsuleConfig.INSTANCE;
        blurConfig.setCornerRadius(capsuleConfig.getDefaultRadius());
        viewBlurProxyRequireBlurProxyForView.getBlurConfig().setSupportMetaBall(false);
        viewBlurProxyRequireBlurProxyForView.getBlurConfig().setRadiusWeight(null);
        viewBlurProxyRequireBlurProxyForView.getBlurConfig().setGradientStrokeCornerParam(SmoothRoundEx.INSTANCE.createMetaBallsCornerParams(capsuleConfig.getDefaultRadius()));
        viewBlurProxyRequireBlurProxyForView.setBlurType(ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE);
        viewBlurProxyRequireBlurProxyForView.applyBlurConfig();
        return viewBlurProxyRequireBlurProxyForView;
    }
}
