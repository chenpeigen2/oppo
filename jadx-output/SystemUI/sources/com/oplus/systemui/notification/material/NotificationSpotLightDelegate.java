package com.oplus.systemui.notification.material;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.oplus.systemui.notification.base.radius.NotificationPath;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import com.oplus.systemui.notification.material.NotificationSpotLightParams;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationSpotLightDelegate {
    private static final String TAG = "NotificationSpotLightDelegate";
    private final Runnable availabilityListener;
    private ClipSpec cachedClipSpec;
    public int capsuleSpotLightAlpha;
    private final Path defaultClipPath;
    private final RectF defaultClipRectF;
    private final NotificationPath defaultOplusPath;
    private final NotificationSpotLightDelegate$detachListener$1 detachListener;
    private final NotificationSpotLightDelegate$drawableCallback$1 drawableCallback;
    private KeyguardStateController keyguardStateController;
    private SpotLightPressPhase pressPhase;
    public float radius;
    private View sessionHost;
    private final Lazy spotLightDrawable$delegate;
    private final Runnable uiModeListener;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new NotificationSpotLightDelegate$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClipSpec {
        public final int bottom;
        public final float bottomCornerRadius;
        public final int left;
        public final int right;
        public final int top;
        public final float topCornerRadius;
        public final boolean useSmoothRadius;

        public ClipSpec(int i, int i2, int i3, int i4, float f, float f2, boolean z) {
            this.left = i;
            this.top = i2;
            this.right = i3;
            this.bottom = i4;
            this.topCornerRadius = f;
            this.bottomCornerRadius = f2;
            this.useSmoothRadius = z;
        }

        public final ClipSpec copy(int i, int i2, int i3, int i4, float f, float f2, boolean z) {
            return new ClipSpec(i, i2, i3, i4, f, f2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClipSpec)) {
                return false;
            }
            ClipSpec clipSpec = (ClipSpec) obj;
            return this.left == clipSpec.left && this.top == clipSpec.top && this.right == clipSpec.right && this.bottom == clipSpec.bottom && Float.compare(this.topCornerRadius, clipSpec.topCornerRadius) == 0 && Float.compare(this.bottomCornerRadius, clipSpec.bottomCornerRadius) == 0 && this.useSmoothRadius == clipSpec.useSmoothRadius;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final float getBottomCornerRadius() {
            return this.bottomCornerRadius;
        }

        public final int getHeight() {
            return this.bottom - this.top;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getRight() {
            return this.right;
        }

        public final int getTop() {
            return this.top;
        }

        public final float getTopCornerRadius() {
            return this.topCornerRadius;
        }

        public final boolean getUseSmoothRadius() {
            return this.useSmoothRadius;
        }

        public final int getWidth() {
            return this.right - this.left;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.useSmoothRadius) + ChangeSize$$ExternalSyntheticOutline0.m(this.bottomCornerRadius, ChangeSize$$ExternalSyntheticOutline0.m(this.topCornerRadius, MonoSpline$$ExternalSyntheticOutline0.m(this.bottom, MonoSpline$$ExternalSyntheticOutline0.m(this.right, MonoSpline$$ExternalSyntheticOutline0.m(this.top, Integer.hashCode(this.left) * 31, 31), 31), 31), 31), 31);
        }

        public String toString() {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("ClipSpec(left=", this.left, this.top, ", top=", ", right=");
            RectList$$ExternalSyntheticOutline0.m(this.right, this.bottom, ", bottom=", ", topCornerRadius=", sbM);
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.topCornerRadius, ", bottomCornerRadius=", this.bottomCornerRadius, ", useSmoothRadius=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, this.useSmoothRadius);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface NotificationSpotLightClipPathProvider {
        ClipSpec getClipSpec();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class SpotLightPressPhase {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SpotLightPressPhase[] $VALUES;
        public static final SpotLightPressPhase ENDING_WAIT_EXTINGUISH;
        public static final SpotLightPressPhase GLOWING;
        public static final SpotLightPressPhase OUTSIDE_SETTLED;
        public static final SpotLightPressPhase OUTSIDE_WAIT_EXTINGUISH;
        public static final SpotLightPressPhase SWIPE_EXPAND_SETTLED;
        public static final SpotLightPressPhase SWIPE_EXPAND_WAIT_EXTINGUISH;
        public static final SpotLightPressPhase UNDEFINED;

        static {
            SpotLightPressPhase spotLightPressPhase = new SpotLightPressPhase("UNDEFINED", 0);
            UNDEFINED = spotLightPressPhase;
            SpotLightPressPhase spotLightPressPhase2 = new SpotLightPressPhase("GLOWING", 1);
            GLOWING = spotLightPressPhase2;
            SpotLightPressPhase spotLightPressPhase3 = new SpotLightPressPhase("OUTSIDE_WAIT_EXTINGUISH", 2);
            OUTSIDE_WAIT_EXTINGUISH = spotLightPressPhase3;
            SpotLightPressPhase spotLightPressPhase4 = new SpotLightPressPhase("OUTSIDE_SETTLED", 3);
            OUTSIDE_SETTLED = spotLightPressPhase4;
            SpotLightPressPhase spotLightPressPhase5 = new SpotLightPressPhase("ENDING_WAIT_EXTINGUISH", 4);
            ENDING_WAIT_EXTINGUISH = spotLightPressPhase5;
            SpotLightPressPhase spotLightPressPhase6 = new SpotLightPressPhase("SWIPE_EXPAND_WAIT_EXTINGUISH", 5);
            SWIPE_EXPAND_WAIT_EXTINGUISH = spotLightPressPhase6;
            SpotLightPressPhase spotLightPressPhase7 = new SpotLightPressPhase("SWIPE_EXPAND_SETTLED", 6);
            SWIPE_EXPAND_SETTLED = spotLightPressPhase7;
            SpotLightPressPhase[] spotLightPressPhaseArr = {spotLightPressPhase, spotLightPressPhase2, spotLightPressPhase3, spotLightPressPhase4, spotLightPressPhase5, spotLightPressPhase6, spotLightPressPhase7};
            $VALUES = spotLightPressPhaseArr;
            $ENTRIES = EnumEntriesKt.enumEntries(spotLightPressPhaseArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SpotLightPressPhase valueOf(String str) {
            return (SpotLightPressPhase) Enum.valueOf(SpotLightPressPhase.class, str);
        }

        public static SpotLightPressPhase[] values() {
            return (SpotLightPressPhase[]) $VALUES.clone();
        }
    }

    public NotificationSpotLightDelegate() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        NotificationSpotLightDelegate$$ExternalSyntheticLambda1 notificationSpotLightDelegate$$ExternalSyntheticLambda1 = new NotificationSpotLightDelegate$$ExternalSyntheticLambda1();
        notificationSpotLightDelegate$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.spotLightDrawable$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) notificationSpotLightDelegate$$ExternalSyntheticLambda1);
        this.pressPhase = SpotLightPressPhase.UNDEFINED;
        NotificationSpotLightDelegate$uiModeListener$1 notificationSpotLightDelegate$uiModeListener$1 = new NotificationSpotLightDelegate$uiModeListener$1(1);
        notificationSpotLightDelegate$uiModeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.availabilityListener = notificationSpotLightDelegate$uiModeListener$1;
        NotificationSpotLightDelegate$uiModeListener$1 notificationSpotLightDelegate$uiModeListener$12 = new NotificationSpotLightDelegate$uiModeListener$1(0);
        notificationSpotLightDelegate$uiModeListener$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.uiModeListener = notificationSpotLightDelegate$uiModeListener$12;
        Path path = new Path();
        this.defaultClipPath = path;
        this.defaultClipRectF = new RectF();
        this.defaultOplusPath = new NotificationPath(path);
        this.capsuleSpotLightAlpha = 255;
        NotificationSpotLightDelegate$drawableCallback$1 notificationSpotLightDelegate$drawableCallback$1 = new NotificationSpotLightDelegate$drawableCallback$1();
        notificationSpotLightDelegate$drawableCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.drawableCallback = notificationSpotLightDelegate$drawableCallback$1;
        NotificationSpotLightDelegate$detachListener$1 notificationSpotLightDelegate$detachListener$1 = new NotificationSpotLightDelegate$detachListener$1();
        notificationSpotLightDelegate$detachListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.detachListener = notificationSpotLightDelegate$detachListener$1;
    }

    public static final void access$drawInternal(NotificationSpotLightDelegate notificationSpotLightDelegate, View view, Canvas canvas, NotificationSpotLightClipPathProvider notificationSpotLightClipPathProvider) {
        SpotLightPressPhase spotLightPressPhase;
        SpotLightPressPhase spotLightPressPhase2;
        SpotLightPressPhase spotLightPressPhase3;
        SpotLightPressPhase spotLightPressPhase4;
        SpotLightPressPhase spotLightPressPhase5;
        notificationSpotLightDelegate.getClass();
        if (!NotificationSpotLightEffectManager.spotLightEnabled || notificationSpotLightDelegate.sessionHost != view || (spotLightPressPhase = notificationSpotLightDelegate.pressPhase) == (spotLightPressPhase2 = SpotLightPressPhase.UNDEFINED) || spotLightPressPhase == (spotLightPressPhase3 = SpotLightPressPhase.OUTSIDE_SETTLED) || spotLightPressPhase == (spotLightPressPhase4 = SpotLightPressPhase.SWIPE_EXPAND_SETTLED)) {
            return;
        }
        ClipSpec clipSpec = null;
        if (notificationSpotLightClipPathProvider != null) {
            ClipSpec clipSpec2 = notificationSpotLightClipPathProvider.getClipSpec();
            if (clipSpec2 != null && clipSpec2.getWidth() > 0 && clipSpec2.getHeight() > 0) {
                clipSpec = clipSpec2;
            }
        } else {
            int width = view.getWidth();
            int iSpotLightHostHeight = spotLightHostHeight(view);
            if (width > 0 && iSpotLightHostHeight > 0) {
                float f = notificationSpotLightDelegate.radius;
                clipSpec = new ClipSpec(0, 0, width, iSpotLightHostHeight, f, f, true);
            }
        }
        if (clipSpec == null) {
            return;
        }
        if (NotificationSpotLightEffectManager.spotLightEnabled && (spotLightPressPhase5 = notificationSpotLightDelegate.pressPhase) != spotLightPressPhase2 && spotLightPressPhase5 != spotLightPressPhase3 && spotLightPressPhase5 != spotLightPressPhase4) {
            int width2 = view.getWidth();
            int iSpotLightHostHeight2 = spotLightHostHeight(view);
            if (width2 > 0 && iSpotLightHostHeight2 > 0) {
                notificationSpotLightDelegate.getSpotLightDrawable().setBounds(0, 0, width2, iSpotLightHostHeight2);
            }
        }
        notificationSpotLightDelegate.getSpotLightDrawable().setAlpha(view instanceof CapsuleItemView ? notificationSpotLightDelegate.capsuleSpotLightAlpha : 255);
        if (!clipSpec.equals(notificationSpotLightDelegate.cachedClipSpec)) {
            notificationSpotLightDelegate.cachedClipSpec = clipSpec;
            notificationSpotLightDelegate.defaultClipPath.reset();
            notificationSpotLightDelegate.defaultClipRectF.set(clipSpec.getLeft(), clipSpec.getTop(), clipSpec.getRight(), clipSpec.getBottom());
            if (clipSpec.getUseSmoothRadius()) {
                notificationSpotLightDelegate.defaultOplusPath.addSmoothRoundRect(notificationSpotLightDelegate.defaultClipRectF, clipSpec.getTopCornerRadius(), clipSpec.getBottomCornerRadius());
            } else {
                notificationSpotLightDelegate.defaultClipPath.addRoundRect(notificationSpotLightDelegate.defaultClipRectF, clipSpec.getTopCornerRadius(), clipSpec.getBottomCornerRadius(), Path.Direction.CW);
            }
        }
        Path path = notificationSpotLightDelegate.defaultClipPath;
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            notificationSpotLightDelegate.getSpotLightDrawable().draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    public static final void access$onSpotLightProgress(NotificationSpotLightDelegate notificationSpotLightDelegate, COUISpotLightEffectDrawable cOUISpotLightEffectDrawable, float f) {
        if (cOUISpotLightEffectDrawable == notificationSpotLightDelegate.getSpotLightDrawable() && notificationSpotLightDelegate.sessionHost != null && f <= 0.01f) {
            int iOrdinal = notificationSpotLightDelegate.pressPhase.ordinal();
            if (iOrdinal == 2) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "NotificationSpotLightDelegate-->[NotifCard-SpotLight] extinguish finish (paused outside)");
                }
                notificationSpotLightDelegate.setPressPhase(SpotLightPressPhase.OUTSIDE_SETTLED);
                return;
            }
            if (iOrdinal != 4) {
                if (iOrdinal != 5) {
                    return;
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "NotificationSpotLightDelegate-->[NotifCard-SpotLight] extinguish finish (swipe expand suppressed)");
                }
                notificationSpotLightDelegate.setPressPhase(SpotLightPressPhase.SWIPE_EXPAND_SETTLED);
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationSpotLightDelegate-->[NotifCard-SpotLight] extinguish finish");
            }
            notificationSpotLightDelegate.setPressPhase(SpotLightPressPhase.UNDEFINED);
            notificationSpotLightDelegate.getSpotLightDrawable().setCallback(null);
            Trace.traceBegin(8L, "NotifCard-SpotLight finish");
            notificationSpotLightDelegate.getSpotLightDrawable().setEnabled(false);
            Trace.traceEnd(8L);
            notificationSpotLightDelegate.sessionHost = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$onTouchEventInternal(com.oplus.systemui.notification.material.NotificationSpotLightDelegate r18, android.view.View r19, android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.material.NotificationSpotLightDelegate.access$onTouchEventInternal(com.oplus.systemui.notification.material.NotificationSpotLightDelegate, android.view.View, android.view.MotionEvent):void");
    }

    public static final void access$registerGlobalListeners(NotificationSpotLightDelegate notificationSpotLightDelegate) {
        NotificationSpotLightEffectManager.addOnSpotLightAvailabilityChangedListener(notificationSpotLightDelegate.availabilityListener);
        NotificationSpotLightEffectManager.addOnSpotLightUiModeChangedListener(notificationSpotLightDelegate.uiModeListener);
    }

    public static final void access$suppressUntilPointerUpInternal(NotificationSpotLightDelegate notificationSpotLightDelegate, View view, boolean z) {
        SpotLightPressPhase spotLightPressPhase;
        SpotLightPressPhase spotLightPressPhase2;
        if (notificationSpotLightDelegate.sessionHost != view || (spotLightPressPhase = notificationSpotLightDelegate.pressPhase) == (spotLightPressPhase2 = SpotLightPressPhase.SWIPE_EXPAND_WAIT_EXTINGUISH) || spotLightPressPhase == SpotLightPressPhase.SWIPE_EXPAND_SETTLED) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, FileProvider$$ExternalSyntheticOutline0.m("[NotifCard-SpotLight] suppressUntilPointerUp,key=", NotificationSpotLightGestureCoordinator.INSTANCE.getLogKey(view)), null, 8);
        if (z) {
            notificationSpotLightDelegate.getSpotLightDrawable().extinguish();
            notificationSpotLightDelegate.setPressPhase(spotLightPressPhase2);
        } else {
            notificationSpotLightDelegate.endSessionDueToDetach(view);
        }
        view.invalidate();
    }

    public static final void access$syncEnabledState(NotificationSpotLightDelegate notificationSpotLightDelegate) {
        boolean z = NotificationSpotLightEffectManager.spotLightEnabled;
        if (notificationSpotLightDelegate.sessionHost != null) {
            notificationSpotLightDelegate.getSpotLightDrawable().setEnabled(z);
        } else {
            notificationSpotLightDelegate.getSpotLightDrawable().setEnabled(false);
        }
        View view = notificationSpotLightDelegate.sessionHost;
        if (view != null) {
            view.invalidate();
        }
    }

    public static final void draw(View view, Canvas canvas) {
        Companion.draw(view, canvas);
    }

    private final COUISpotLightEffectDrawable getSpotLightDrawable() {
        return (COUISpotLightEffectDrawable) this.spotLightDrawable$delegate.getValue();
    }

    public static final void markLazyParamsKind(View view, NotificationSpotLightParamsKind notificationSpotLightParamsKind) {
        Companion.markLazyParamsKind(view, notificationSpotLightParamsKind);
    }

    public static final void onTouchEvent(View view, MotionEvent motionEvent) {
        Companion.onTouchEvent(view, motionEvent);
    }

    private final void setPressPhase(SpotLightPressPhase spotLightPressPhase) {
        if (this.pressPhase != spotLightPressPhase) {
            this.pressPhase = spotLightPressPhase;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationSpotLightDelegate-->".concat("[NotifCard-SpotLight] pressPhase forward to " + spotLightPressPhase));
            }
        }
    }

    public static int spotLightHostHeight(View view) {
        return view instanceof ExpandableNotificationRow ? ((ExpandableNotificationRow) view).getActualHeight() : view instanceof OplusCustomRow ? ((OplusCustomRow) view).getActualHeight() : view instanceof CapsuleItemView ? ((CapsuleItemView) view).getActualHeight() : view.getHeight();
    }

    public static final void suppressUntilPointerUp(View view, boolean z) {
        Companion.suppressUntilPointerUp(view, z);
    }

    public final void applySpotLightParamsForCurrentUiMode() {
        View view;
        if (NotificationSpotLightEffectManager.spotLightEnabled && (view = this.sessionHost) != null) {
            Object tag = view.getTag(R.id.notification_spotlight_params_kind);
            NotificationSpotLightParamsKind notificationSpotLightParamsKind = tag instanceof NotificationSpotLightParamsKind ? (NotificationSpotLightParamsKind) tag : null;
            if (notificationSpotLightParamsKind == null) {
                notificationSpotLightParamsKind = ((view instanceof ExpandableNotificationRow) && ((ExpandableNotificationRow) view).mIsHeadsUp) ? NotificationSpotLightParamsKind.HEADS_LAYOUT_CARD : NotificationSpotLightParamsKind.NOTIFICATION_CARD;
            }
            if (this.keyguardStateController == null) {
                this.keyguardStateController = (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
            }
            KeyguardStateController keyguardStateController = this.keyguardStateController;
            boolean z = false;
            if (keyguardStateController != null && ((KeyguardStateControllerImpl) keyguardStateController).mShowing) {
                z = true;
            }
            NotificationSpotLightParams.SpotLightEffectParams spotLightEffectParamsResolveSpotLightEffectParams = NotificationSpotLightParams.Companion.resolveSpotLightEffectParams(notificationSpotLightParamsKind);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "NotifCard-SpotLight  CardType = " + notificationSpotLightParamsKind.name() + " spotLightType = " + spotLightEffectParamsResolveSpotLightEffectParams.getSpotLightType() + " isOnKeyguard=" + z, null, 8);
            spotLightEffectParamsResolveSpotLightEffectParams.applyTo(view.getContext(), getSpotLightDrawable(), notificationSpotLightParamsKind, z);
            view.invalidate();
        }
    }

    public final void endSessionDueToDetach(View view) {
        NotificationSpotLightGestureCoordinator.INSTANCE.releaseAllForHost(view);
        getSpotLightDrawable().cancel();
        getSpotLightDrawable().setCallback(null);
        getSpotLightDrawable().setEnabled(false);
        view.removeOnAttachStateChangeListener(this.detachListener);
        view.setTag(R.id.notification_spotlight_detach_registered, null);
        this.sessionHost = null;
        setPressPhase(SpotLightPressPhase.UNDEFINED);
    }

    public final void setLightPosition(int i, MotionEvent motionEvent, View view) {
        boolean z = motionEvent.getActionMasked() == 0;
        int width = z ? view.getWidth() : getSpotLightDrawable().getBounds().width();
        int iSpotLightHostHeight = z ? spotLightHostHeight(view) : getSpotLightDrawable().getBounds().height();
        if (width <= 0 || iSpotLightHostHeight <= 0) {
            return;
        }
        float x = motionEvent.getX(i);
        float y = motionEvent.getY(i);
        if (x > 0.0f) {
            float f = width;
            if (x >= f || y <= 0.0f) {
                return;
            }
            float f2 = iSpotLightHostHeight;
            if (y >= f2) {
                return;
            }
            getSpotLightDrawable().setLightPosition(x / f, y / f2);
        }
    }

    public static final void draw(View view, Canvas canvas, NotificationSpotLightClipPathProvider notificationSpotLightClipPathProvider) {
        Companion.draw(view, canvas, notificationSpotLightClipPathProvider);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        private final NotificationSpotLightDelegate getInstance() {
            return (NotificationSpotLightDelegate) NotificationSpotLightDelegate.instance$delegate.getValue();
        }

        public final void draw(View view, Canvas canvas, NotificationSpotLightClipPathProvider notificationSpotLightClipPathProvider) {
            NotificationSpotLightDelegate.access$drawInternal(getInstance(), view, canvas, notificationSpotLightClipPathProvider);
        }

        public final void init() {
            NotificationSpotLightDelegate.access$registerGlobalListeners(getInstance());
        }

        public final void markLazyParamsKind(View view, NotificationSpotLightParamsKind notificationSpotLightParamsKind) {
            getInstance().getClass();
            view.setTag(R.id.notification_spotlight_params_kind, notificationSpotLightParamsKind);
        }

        public final void onTouchEvent(View view, MotionEvent motionEvent) {
            NotificationSpotLightDelegate.access$onTouchEventInternal(getInstance(), view, motionEvent);
        }

        public final void suppressUntilPointerUp() {
            View view = getInstance().sessionHost;
            if (view == null) {
                return;
            }
            NotificationSpotLightDelegate.access$suppressUntilPointerUpInternal(getInstance(), view, false);
        }

        public final void updateCapsuleSpotLightAlpha(int i) {
            int iCoerceIn = RangesKt___RangesKt.coerceIn(i, 0, 255);
            if (getInstance().capsuleSpotLightAlpha != iCoerceIn) {
                getInstance().capsuleSpotLightAlpha = iCoerceIn;
            }
        }

        public final void draw(View view, Canvas canvas) {
            draw(view, canvas, null);
        }

        public final void suppressUntilPointerUp(View view, boolean z) {
            NotificationSpotLightDelegate.access$suppressUntilPointerUpInternal(getInstance(), view, z);
        }
    }
}
