package com.oplus.systemui.keyguard.anim.transition;

import android.content.Context;
import android.graphics.Rect;
import android.view.ViewRootImpl;
import com.android.keyguard.KeyguardViewController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import kotlin.collections.IntIterator;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.TimeoutCancellationException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusGetOpenStartRectUtilKt {
    private static final String START_RECT_METHOD = "onActionAnimationPosition";
    private static final String START_RECT_URI = "content://com.oplus.gesture.actionbuttonkey.ActionRemoteStartContentProvider";
    private static final String TAG = "OplusGetOpenStartRectUtil";

    public static final Rect getOpenStartRect(Context context, int[] iArr, KeyguardStateControllerImpl keyguardStateControllerImpl, KeyguardViewController keyguardViewController) {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isLargeScreenFolding() || !keyguardStateControllerImpl.mSecure || (!keyguardStateControllerImpl.mKeyguardGoingAway && !keyguardStateControllerImpl.isUnlocked())) {
            return parseOpenStartRectByKeyPositionInSpruce(iArr, keyguardViewController);
        }
        try {
            return (Rect) BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new OplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1(context, keyguardViewController, null));
        } catch (TimeoutCancellationException e) {
            KgdLogUtil.e(TAG, "getOpenStartRectByContentProvider timeout: " + e.getMessage());
            return new Rect();
        } catch (Exception e2) {
            KgdLogUtil.e(TAG, "getOpenStartRectByContentProvider failed: " + e2.getMessage());
            return new Rect();
        }
    }

    public static final Rect parseOpenStartRectByKeyPositionInSpruce(int[] iArr, KeyguardViewController keyguardViewController) {
        ViewRootImpl viewRootImpl = keyguardViewController.getViewRootImpl();
        if (viewRootImpl == null) {
            return new Rect();
        }
        int width = viewRootImpl.getWidth();
        int height = viewRootImpl.getHeight();
        if (iArr == null || iArr.length != 4) {
            return new Rect(0, 0, width, height);
        }
        IntIterator it = ArrayIteratorsKt.iterator(iArr);
        int iNextInt = it.nextInt();
        int iNextInt2 = it.nextInt();
        it.nextInt();
        int iNextInt3 = it.nextInt() - iNextInt2;
        return new Rect(iNextInt, iNextInt2, (height * iNextInt3 != 0 ? (int) (((width * 1.0f) / height) * iNextInt3) : 0) + iNextInt, iNextInt3 + iNextInt2);
    }
}
