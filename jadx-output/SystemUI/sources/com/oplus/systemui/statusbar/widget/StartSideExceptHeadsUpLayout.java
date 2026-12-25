package com.oplus.systemui.statusbar.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.oplus.systemui.seamless.widget.StartSideFakeFrame;
import com.oplus.systemui.seamless.widget.StatusBarFakeFrame;
import com.oplus.systemui.statusbar.seeding.DIRECTION;
import com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher;
import com.oplus.systemui.statusbar.seeding.IScaledAncestorView;
import com.oplus.systemui.statusbar.seeding.IScaledAncestorViewKt;
import com.oplus.systemui.statusbar.seeding.ScaleChangedListener;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StartSideExceptHeadsUpLayout extends LinearLayout implements CoordAnimIcon, HiddenIconDispatcher.HiddenReceiver, IScaledAncestorView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StartSideExceptHeadsUpLayout";
    private ArrayList<StatusBarFakeFrame> fakeViews;
    public boolean scaleAnimateEnable;
    private final Lazy scaleAnimatorUpdateListener$delegate;
    private List<ScaleChangedListener> scaleChangedListeners;
    public boolean scaled;
    public float transXForCoord;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public StartSideExceptHeadsUpLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.scaleAnimateEnable = true;
        this.fakeViews = new ArrayList<>();
        StartSideExceptHeadsUpLayout$$ExternalSyntheticLambda0 startSideExceptHeadsUpLayout$$ExternalSyntheticLambda0 = new StartSideExceptHeadsUpLayout$$ExternalSyntheticLambda0();
        startSideExceptHeadsUpLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.scaleAnimatorUpdateListener$delegate = LazyKt__LazyJVMKt.lazy(startSideExceptHeadsUpLayout$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.systemui.statusbar.seeding.IScaledAncestorView
    public /* bridge */ /* synthetic */ void addScaleChangedListener(ScaleChangedListener scaleChangedListener) {
        super.addScaleChangedListener(scaleChangedListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (getTransXForCoord() == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.translate(getTransXForCoord(), 0.0f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("StartSideExceptHeadsUpLayout state: ");
        printWriter.println(" scaled=" + this.scaled + " scaleX=" + getScaleX());
        float transXForCoord = getTransXForCoord();
        StringBuilder sb = new StringBuilder(" transXForCoord=");
        sb.append(transXForCoord);
        printWriter.println(sb.toString());
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(" transX=", getTranslationX(), printWriter);
    }

    public final ArrayList<StatusBarFakeFrame> getFakeViews() {
        return this.fakeViews;
    }

    @Override // com.oplus.systemui.statusbar.seeding.IScaledAncestorView
    public DIRECTION getPivotXDirection() {
        return isLayoutRtl() ? DIRECTION.RIGHT : DIRECTION.LEFT;
    }

    @Override // com.oplus.systemui.statusbar.seeding.IScaledAncestorView
    public boolean getScaleAnimateEnable() {
        return this.scaleAnimateEnable;
    }

    public final ValueAnimator.AnimatorUpdateListener getScaleAnimatorUpdateListener() {
        return (ValueAnimator.AnimatorUpdateListener) this.scaleAnimatorUpdateListener$delegate.getValue();
    }

    @Override // com.oplus.systemui.statusbar.seeding.IScaledAncestorView
    public List<ScaleChangedListener> getScaleChangedListeners() {
        return this.scaleChangedListeners;
    }

    /*  JADX ERROR: NullPointerException in pass: IfRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:100)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:161)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // com.oplus.systemui.statusbar.seeding.IScaledAncestorView
    public final float getScaleFraction(boolean r1) {
        /*
            r0 = this;
            if (r1 == 0) goto L10
            android.content.Context r0 = r0.getContext()
            boolean r0 = com.oplus.systemui.notification.utlils.DeviceStateUtils.isPortraitInSmallScreen$default(r0)
            if (r0 == 0) goto L10
            r0 = 1064514355(0x3f733333, float:0.95)
            return r0
        L10:
            r0 = 1065353216(0x3f800000, float:1.0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.widget.StartSideExceptHeadsUpLayout.getScaleFraction(boolean):float");
    }

    @Override // com.oplus.systemui.statusbar.seeding.IScaledAncestorView
    public ViewGroup getScaledAncestorView() {
        return this;
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon
    public float getTransXForCoord() {
        return this.transXForCoord;
    }

    @Override // com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher.HiddenReceiver
    public void onHiddenChanged(ArrayList<Rect> arrayList, boolean z) {
        if (z != this.scaled) {
            this.scaled = z;
            boolean zIsSupportCapsuleFake = SeedlingPluginManager.Companion.isSupportCapsuleFake(getContext());
            boolean z2 = getScaleAnimateEnable() && (isShown() || zIsSupportCapsuleFake);
            float f = z ? 0.95f : 1.0f;
            IScaledAncestorViewKt.applyAncestorViewScale$default(this, f, z2, zIsSupportCapsuleFake ? getScaleAnimatorUpdateListener() : null, 8);
            if (z2) {
                return;
            }
            onScaleChanged$1(f);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        setPivotX(getPivotXDirection() == DIRECTION.LEFT ? 0.0f : getWidth());
        setPivotY(getHeight() / 2.0f);
        super.onLayout(z, i, i2, i3, i4);
    }

    public final void onScaleChanged$1(float f) {
        Iterator<StatusBarFakeFrame> it = this.fakeViews.iterator();
        while (it.hasNext()) {
            StatusBarFakeFrame next = it.next();
            if (next instanceof StartSideFakeFrame) {
                StartSideFakeFrame startSideFakeFrame = (StartSideFakeFrame) next;
                startSideFakeFrame.parentWidth = getWidth();
                startSideFakeFrame.targetScale = f;
                if (startSideFakeFrame.getHasBind()) {
                    startSideFakeFrame.updateStartSideScale();
                }
            }
        }
    }

    @Override // com.oplus.systemui.statusbar.seeding.IScaledAncestorView
    public /* bridge */ /* synthetic */ void removeScaleChangedListener(ScaleChangedListener scaleChangedListener) {
        super.removeScaleChangedListener(scaleChangedListener);
    }

    public final void setFakeViews(ArrayList<StatusBarFakeFrame> arrayList) {
        this.fakeViews = arrayList;
    }

    @Override // com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher.HiddenReceiver
    public /* bridge */ /* synthetic */ void setHiddenIconListChanged(boolean z, ArrayList arrayList) {
        super.setHiddenIconListChanged(z, arrayList);
    }

    @Override // com.oplus.systemui.statusbar.seeding.IScaledAncestorView
    public void setScaleAnimateEnable(boolean z) {
        this.scaleAnimateEnable = z;
    }

    @Override // com.oplus.systemui.statusbar.seeding.IScaledAncestorView
    public void setScaleChangedListeners(List<ScaleChangedListener> list) {
        this.scaleChangedListeners = list;
    }

    @Override // com.oplus.systemui.statusbar.seeding.anim.CoordAnimIcon
    public void setTransXForCoord(float f) {
        if (this.transXForCoord == f) {
            return;
        }
        this.transXForCoord = f;
        invalidate();
    }
}
