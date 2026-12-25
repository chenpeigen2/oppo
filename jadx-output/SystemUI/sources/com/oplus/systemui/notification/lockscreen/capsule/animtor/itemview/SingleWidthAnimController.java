package com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview.CapsuleItemBaseAnimator;
import com.oplus.systemui.notification.lockscreen.effect.CapsuleAnimUtilsKt;
import com.oplus.systemui.notification.lockscreen.olivelink.CapsuleSpringAnimParams;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SingleWidthAnimController extends WidthAnimController {
    private final Set<COUISpringAnimation> childAnims;
    private final Function0 onAnimEnd;
    private final Function0 onAnimStart;
    private final CapsuleItemBaseAnimator.ItemAnimatorUpdater onAnimUpdate;
    private final CapsuleSpringAnimParams.CapsuleItemSpringData springData;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview.SingleWidthAnimController$4, reason: invalid class name */
    public final class AnonymousClass4 implements COUIDynamicAnimation.OnAnimationUpdateListener {
        public /* synthetic */ SingleWidthAnimController this$0;

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
        public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
            SingleWidthAnimController singleWidthAnimController = this.this$0;
            singleWidthAnimController.getCurUpdateData().setWidth(f);
            singleWidthAnimController.getOnAnimUpdate().update(singleWidthAnimController.getCurUpdateData());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview.SingleWidthAnimController$startAnim$1, reason: invalid class name */
    public final class AnonymousClass1 implements COUIDynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ boolean $addItem;
        public /* synthetic */ ItemAnimatorFinished $onItemAnimatorFinished;
        public /* synthetic */ SingleWidthAnimController this$0;

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            SingleWidthAnimController singleWidthAnimController = this.this$0;
            Iterator<T> it = singleWidthAnimController.getChildAnims().iterator();
            while (it.hasNext()) {
                singleWidthAnimController.stopAnim((COUISpringAnimation) it.next());
            }
            singleWidthAnimController.getOnAnimEnd().invoke();
            ((CapsuleItemBaseAnimator) this.$onItemAnimatorFinished).onItemAnimatorFinished(this.$addItem);
        }
    }

    public SingleWidthAnimController(CapsuleSpringAnimParams.CapsuleItemSpringData capsuleItemSpringData, Function0 function0, Function0 function02, CapsuleItemBaseAnimator.ItemAnimatorUpdater itemAnimatorUpdater) {
        this.springData = capsuleItemSpringData;
        this.onAnimStart = function0;
        this.onAnimEnd = function02;
        this.onAnimUpdate = itemAnimatorUpdater;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.childAnims = linkedHashSet;
        linkedHashSet.add(capsuleItemSpringData.getHeightSpringAnim());
        linkedHashSet.add(capsuleItemSpringData.getP1BlurSpringAnim());
        COUISpringAnimation heightSpringAnim = capsuleItemSpringData.getHeightSpringAnim();
        SingleWidthAnimController$$ExternalSyntheticLambda0 singleWidthAnimController$$ExternalSyntheticLambda0 = new SingleWidthAnimController$$ExternalSyntheticLambda0(0);
        singleWidthAnimController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        CapsuleAnimUtilsKt.addUpdater(heightSpringAnim, singleWidthAnimController$$ExternalSyntheticLambda0);
        COUISpringAnimation p1BlurSpringAnim = capsuleItemSpringData.getP1BlurSpringAnim();
        SingleWidthAnimController$$ExternalSyntheticLambda0 singleWidthAnimController$$ExternalSyntheticLambda02 = new SingleWidthAnimController$$ExternalSyntheticLambda0(1);
        singleWidthAnimController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        CapsuleAnimUtilsKt.addUpdater(p1BlurSpringAnim, singleWidthAnimController$$ExternalSyntheticLambda02);
        COUISpringAnimation widthSpringAnim = capsuleItemSpringData.getWidthSpringAnim();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        widthSpringAnim.addUpdateListener(anonymousClass4);
    }

    public final Set<COUISpringAnimation> getChildAnims() {
        return this.childAnims;
    }

    public final Function0 getOnAnimEnd() {
        return this.onAnimEnd;
    }

    public final Function0 getOnAnimStart() {
        return this.onAnimStart;
    }

    public final CapsuleItemBaseAnimator.ItemAnimatorUpdater getOnAnimUpdate() {
        return this.onAnimUpdate;
    }

    public final CapsuleSpringAnimParams.CapsuleItemSpringData getSpringData() {
        return this.springData;
    }

    @Override // com.oplus.systemui.notification.lockscreen.capsule.animtor.itemview.WidthAnimController
    public void startAnim(ItemAnimatorFinished itemAnimatorFinished, boolean z) {
        this.onAnimStart.invoke();
        COUISpringAnimation widthSpringAnim = this.springData.getWidthSpringAnim();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$onItemAnimatorFinished = itemAnimatorFinished;
        anonymousClass1.$addItem = z;
        VarHandle.storeStoreFence();
        widthSpringAnim.addEndListener(anonymousClass1);
        this.springData.getWidthSpringAnim().start();
        Iterator<T> it = this.childAnims.iterator();
        while (it.hasNext()) {
            ((COUISpringAnimation) it.next()).start();
        }
    }
}
