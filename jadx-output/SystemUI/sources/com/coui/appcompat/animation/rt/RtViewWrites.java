package com.coui.appcompat.animation.rt;

import android.os.Handler;
import android.view.View;
import com.coui.appcompat.animation.util.COUIAnimationVersionUtil;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.oplus.animation.OplusAsyncAnimatorUtils;
import com.oplus.view.OplusView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RtViewWrites {
    public static final RtViewWrites INSTANCE = new RtViewWrites();

    public static void notifyAfterAsyncRtWrite(View view) {
        try {
            new OplusView(view).damageInParent();
        } catch (Throwable unused) {
            view.postInvalidateOnAnimation();
        }
    }

    public static final void setAlpha(View view, float f, boolean z) {
        if (view == null) {
            return;
        }
        INSTANCE.getClass();
        if (!shouldUseRtWrite(view, z)) {
            view.setAlpha(f);
        } else {
            OplusAsyncAnimatorUtils.setAlpha(view, f);
            notifyAfterAsyncRtWrite(view);
        }
    }

    public static final void setRotation(View view, float f, boolean z) {
        if (view == null) {
            return;
        }
        INSTANCE.getClass();
        if (!shouldUseRtWrite(view, z)) {
            view.setRotation(f);
        } else {
            OplusAsyncAnimatorUtils.setRotation(view, f);
            notifyAfterAsyncRtWrite(view);
        }
    }

    public static final void setRotationX(View view, float f, boolean z) {
        if (view == null) {
            return;
        }
        INSTANCE.getClass();
        if (!shouldUseRtWrite(view, z)) {
            view.setRotationX(f);
        } else {
            OplusAsyncAnimatorUtils.setRotationX(view, f);
            notifyAfterAsyncRtWrite(view);
        }
    }

    public static final void setRotationY(View view, float f, boolean z) {
        if (view == null) {
            return;
        }
        INSTANCE.getClass();
        if (!shouldUseRtWrite(view, z)) {
            view.setRotationY(f);
        } else {
            OplusAsyncAnimatorUtils.setRotationY(view, f);
            notifyAfterAsyncRtWrite(view);
        }
    }

    public static final void setScaleX(View view, float f, boolean z) {
        if (view == null) {
            return;
        }
        INSTANCE.getClass();
        if (shouldUseRtWrite(view, z)) {
            OplusAsyncAnimatorUtils.setScaleX(view, f);
            notifyAfterAsyncRtWrite(view);
        } else {
            view.setScaleX(f);
        }
        syncBlurCornerRadiusIfNeeded(f, view.getScaleY(), view);
    }

    public static final void setScaleXY(View view, float f, float f2, boolean z) {
        if (view == null) {
            return;
        }
        INSTANCE.getClass();
        if (shouldUseRtWrite(view, z)) {
            OplusAsyncAnimatorUtils.setScaleX(view, f);
            OplusAsyncAnimatorUtils.setScaleY(view, f2);
            notifyAfterAsyncRtWrite(view);
        } else {
            view.setScaleX(f);
            view.setScaleY(f2);
        }
        syncBlurCornerRadiusIfNeeded(f, f2, view);
    }

    public static final void setScaleY(View view, float f, boolean z) {
        if (view == null) {
            return;
        }
        INSTANCE.getClass();
        if (shouldUseRtWrite(view, z)) {
            OplusAsyncAnimatorUtils.setScaleY(view, f);
            notifyAfterAsyncRtWrite(view);
        } else {
            view.setScaleY(f);
        }
        syncBlurCornerRadiusIfNeeded(view.getScaleX(), f, view);
    }

    public static final void setTranslationX(View view, float f, boolean z) {
        if (view == null) {
            return;
        }
        INSTANCE.getClass();
        if (!shouldUseRtWrite(view, z)) {
            view.setTranslationX(f);
        } else {
            OplusAsyncAnimatorUtils.setTranslationX(view, f);
            notifyAfterAsyncRtWrite(view);
        }
    }

    public static final void setTranslationXY(View view, float f, float f2, boolean z) {
        if (view == null) {
            return;
        }
        INSTANCE.getClass();
        if (!shouldUseRtWrite(view, z)) {
            view.setTranslationX(f);
            view.setTranslationY(f2);
        } else {
            OplusAsyncAnimatorUtils.setTranslationX(view, f);
            OplusAsyncAnimatorUtils.setTranslationY(view, f2);
            notifyAfterAsyncRtWrite(view);
        }
    }

    public static final void setTranslationY(View view, float f, boolean z) {
        if (view == null) {
            return;
        }
        INSTANCE.getClass();
        if (!shouldUseRtWrite(view, z)) {
            view.setTranslationY(f);
        } else {
            OplusAsyncAnimatorUtils.setTranslationY(view, f);
            notifyAfterAsyncRtWrite(view);
        }
    }

    public static final void setTranslationZ(View view, float f, boolean z) {
        if (view == null) {
            return;
        }
        INSTANCE.getClass();
        if (!shouldUseRtWrite(view, z)) {
            view.setTranslationZ(f);
        } else {
            OplusAsyncAnimatorUtils.setTranslationZ(view, f);
            notifyAfterAsyncRtWrite(view);
        }
    }

    public static boolean shouldUseRtWrite(View view, boolean z) {
        if (z) {
            int oSVersionCode = COUIAnimationVersionUtil.getOSVersionCode();
            if ((oSVersionCode > 37 || (oSVersionCode == 37 && COUIAnimationVersionUtil.getSDKSubVersion() >= 15)) && view.isAttachedToWindow()) {
                return true;
            }
        }
        return false;
    }

    public static void syncBlurCornerRadiusIfNeeded(float f, float f2, View view) {
        if (view.isAttachedToWindow()) {
            RoundFrameLayout roundFrameLayout = view instanceof RoundFrameLayout ? (RoundFrameLayout) view : null;
            if (roundFrameLayout == null) {
                return;
            }
            RtViewWrites$$ExternalSyntheticLambda0 rtViewWrites$$ExternalSyntheticLambda0 = new RtViewWrites$$ExternalSyntheticLambda0();
            rtViewWrites$$ExternalSyntheticLambda0.f$0 = view;
            rtViewWrites$$ExternalSyntheticLambda0.f$1 = roundFrameLayout;
            rtViewWrites$$ExternalSyntheticLambda0.f$2 = f;
            rtViewWrites$$ExternalSyntheticLambda0.f$3 = f2;
            VarHandle.storeStoreFence();
            Handler handler = view.getHandler();
            if (handler != null) {
                handler.post(rtViewWrites$$ExternalSyntheticLambda0);
            } else {
                rtViewWrites$$ExternalSyntheticLambda0.run();
            }
        }
    }
}
