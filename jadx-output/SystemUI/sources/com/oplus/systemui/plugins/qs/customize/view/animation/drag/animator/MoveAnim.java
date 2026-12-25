package com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator;

import android.view.View;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.DragAnimationHelper;
import com.oplus.systemui.qs.base.widget.recyclerview.ParallelCOUIRecyclerView;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MoveAnim {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MoveAnim";
    private final Spring bigSizeTranslationSpringOlive;
    private final Spring dropSpringOlive;
    private final float[] finalPosition;
    public boolean followLayoutChange;
    private final int[] intArray;
    private final View.OnLayoutChangeListener layoutChangeListener;
    private final Spring smallSizeTranslationSpringOlive;
    private final Type type;
    private RecyclerView.ViewHolder viewHolder;
    private final COUISpringAnimation xAnimation;
    private final COUISpringAnimation yAnimation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type DRAG;
        public static final Type SWAP;

        static {
            Type type = new Type("DRAG", 0);
            DRAG = type;
            Type type2 = new Type("SWAP", 1);
            SWAP = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MoveAnim$endDragAnim$1, reason: invalid class name */
    public final class AnonymousClass1 implements COUIDynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ Function0 $onAnimationEnd;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MoveAnim this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            switch (this.$r8$classId) {
                case 0:
                    MoveAnim moveAnim = this.this$0;
                    if (!z) {
                        MoveAnim.access$onEndDragAnimComplete(moveAnim, this.$onAnimationEnd);
                    }
                    moveAnim.xAnimation.removeEndListener(this);
                    break;
                default:
                    MoveAnim moveAnim2 = this.this$0;
                    if (!z) {
                        MoveAnim.access$onEndDragAnimComplete(moveAnim2, this.$onAnimationEnd);
                    }
                    moveAnim2.yAnimation.removeEndListener(this);
                    break;
            }
        }
    }

    public MoveAnim(Type type) {
        this.type = type;
        OliveLinkConnector oliveLinkConnector = OliveLinkConnector.INSTANCE;
        this.smallSizeTranslationSpringOlive = OliveLinkConnector.safeSpring$default(oliveLinkConnector, OliveLinkConnector.SEP_QS_SERVER_NAME, "小视图拖拽跟手", 0.14f, 0.12f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
        Spring springSafeSpring$default = OliveLinkConnector.safeSpring$default(oliveLinkConnector, OliveLinkConnector.SEP_QS_SERVER_NAME, "大视图拖拽跟手", 0.14f, 0.15f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
        this.bigSizeTranslationSpringOlive = springSafeSpring$default;
        this.dropSpringOlive = OliveLinkConnector.safeSpring$default(oliveLinkConnector, OliveLinkConnector.SEP_QS_SERVER_NAME, "拖拽松手回弹", 0.16f, 0.45f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
        this.intArray = new int[2];
        this.finalPosition = new float[2];
        DragAnimationHelper.Companion companion = DragAnimationHelper.Companion;
        COUISpringAnimation cOUISpringAnimationAnimateTo = companion.animateTo(springSafeSpring$default.bounce(), springSafeSpring$default.response());
        MoveAnim$xAnimation$1$1 moveAnim$xAnimation$1$1 = new MoveAnim$xAnimation$1$1(0);
        moveAnim$xAnimation$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimationAnimateTo.addUpdateListener(moveAnim$xAnimation$1$1);
        MoveAnim$xAnimation$1$2 moveAnim$xAnimation$1$2 = new MoveAnim$xAnimation$1$2(0);
        moveAnim$xAnimation$1$2.this$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimationAnimateTo.addEndListener(moveAnim$xAnimation$1$2);
        this.xAnimation = cOUISpringAnimationAnimateTo;
        COUISpringAnimation cOUISpringAnimationAnimateTo2 = companion.animateTo(springSafeSpring$default.bounce(), springSafeSpring$default.response());
        MoveAnim$xAnimation$1$1 moveAnim$xAnimation$1$12 = new MoveAnim$xAnimation$1$1(1);
        moveAnim$xAnimation$1$12.this$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimationAnimateTo2.addUpdateListener(moveAnim$xAnimation$1$12);
        MoveAnim$xAnimation$1$2 moveAnim$xAnimation$1$22 = new MoveAnim$xAnimation$1$2(1);
        moveAnim$xAnimation$1$22.this$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimationAnimateTo2.addEndListener(moveAnim$xAnimation$1$22);
        this.yAnimation = cOUISpringAnimationAnimateTo2;
        MoveAnim$layoutChangeListener$1 moveAnim$layoutChangeListener$1 = new MoveAnim$layoutChangeListener$1();
        moveAnim$layoutChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.layoutChangeListener = moveAnim$layoutChangeListener$1;
    }

    public static final void access$onEndDragAnimComplete(MoveAnim moveAnim, Function0 function0) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onEndDragAnimComplete", null, 8);
        if (moveAnim.xAnimation.mRunning || moveAnim.yAnimation.mRunning) {
            return;
        }
        function0.invoke();
    }

    private final void setViewHolder(RecyclerView.ViewHolder viewHolder) {
        View view;
        View view2;
        View view3;
        View view4;
        if (Intrinsics.areEqual(this.viewHolder, viewHolder)) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "animate host change, old: " + this.viewHolder + ", new: " + viewHolder, null, 8);
        if (viewHolder != null && (view4 = viewHolder.itemView) != null) {
            initLocation(view4);
        }
        int[] iArr = this.intArray;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(iArr[0], iArr[1], "animate host change, location: ", ", "), null, 8);
        RecyclerView.ViewHolder viewHolder2 = this.viewHolder;
        if (viewHolder2 != null) {
            int[] iArr2 = new int[2];
            viewHolder2.itemView.getLocationInWindow(iArr2);
            if (viewHolder != null && (view3 = viewHolder.itemView) != null) {
                float f = iArr2[0];
                int[] iArr3 = this.intArray;
                updateTranslation(f - iArr3[0], iArr2[1] - iArr3[1], view3);
            }
            updateTranslation(0.0f, 0.0f, viewHolder2.itemView);
            viewHolder2.itemView.removeOnLayoutChangeListener(this.layoutChangeListener);
            if (this.xAnimation.mRunning || this.yAnimation.mRunning) {
                ParallelCOUIRecyclerView.Companion companion = ParallelCOUIRecyclerView.Companion;
                companion.ignoreParentBounds(viewHolder2.itemView, false);
                if (viewHolder != null && (view2 = viewHolder.itemView) != null) {
                    companion.ignoreParentBounds(view2, true);
                }
            }
        }
        if (viewHolder != null && (view = viewHolder.itemView) != null) {
            view.addOnLayoutChangeListener(this.layoutChangeListener);
        }
        this.viewHolder = viewHolder;
    }

    public final void bindViewHolder(RecyclerView.ViewHolder viewHolder) {
        setViewHolder(viewHolder);
    }

    public final void cancel() {
        this.xAnimation.cancel();
        this.yAnimation.cancel();
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "cancelPressAnim", null, 8);
    }

    public final void endDragAnim(Function0 function0, float f, float f2) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "endDragAnim, locationX: " + f + ", locationY: " + f2, null, 8);
        this.followLayoutChange = true;
        this.xAnimation.getSpring().setBounce(this.dropSpringOlive.bounce());
        this.xAnimation.getSpring().setResponse(this.dropSpringOlive.response());
        this.yAnimation.getSpring().setBounce(this.dropSpringOlive.bounce());
        this.yAnimation.getSpring().setResponse(this.dropSpringOlive.response());
        COUISpringAnimation cOUISpringAnimation = this.xAnimation;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$onAnimationEnd = function0;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(anonymousClass1);
        COUISpringAnimation cOUISpringAnimation2 = this.yAnimation;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        anonymousClass12.$onAnimationEnd = function0;
        VarHandle.storeStoreFence();
        cOUISpringAnimation2.addEndListener(anonymousClass12);
        float[] fArr = this.finalPosition;
        fArr[0] = f;
        fArr[1] = f2;
        this.xAnimation.animateToFinalPosition(f);
        this.yAnimation.animateToFinalPosition(f2);
        tryIgnoreParentBounds();
    }

    public final int[] getIntArray() {
        return this.intArray;
    }

    public final void initLocation(View view) {
        view.getLocationInWindow(this.intArray);
        this.intArray[0] = (int) (Cam$$ExternalSyntheticOutline0.m$1(view.getScaleX() - 1.0f, view.getWidth(), 2.0f, r0[0]) - view.getTranslationX());
        this.intArray[1] = (int) (Cam$$ExternalSyntheticOutline0.m$1(view.getScaleY() - 1.0f, view.getHeight(), 2.0f, r0[1]) - view.getTranslationY());
        int[] iArr = this.intArray;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(iArr[0], iArr[1], "initLocation, x: ", ", y: "), null, 8);
    }

    public final void startDragAnim(float f, float f2, boolean z) {
        RecyclerView.ViewHolder viewHolder = this.viewHolder;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("startDragAnim, locationX: ", f, ", locationY: ", f2, " viewHolder：");
        sbM.append(viewHolder);
        sbM.append(", isSmallSize: ");
        sbM.append(z);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
        if (this.viewHolder == null) {
            return;
        }
        this.followLayoutChange = false;
        Spring spring = z ? this.smallSizeTranslationSpringOlive : this.bigSizeTranslationSpringOlive;
        this.xAnimation.getSpring().setBounce(spring.bounce());
        this.xAnimation.getSpring().setResponse(spring.response());
        this.yAnimation.getSpring().setBounce(spring.bounce());
        this.yAnimation.getSpring().setResponse(spring.response());
        updateTranslation(Float.valueOf(f - this.intArray[0]), Float.valueOf(f2 - this.intArray[1]));
        float[] fArr = this.finalPosition;
        fArr[0] = f;
        fArr[1] = f2;
        this.xAnimation.setStartValue(f);
        this.yAnimation.setStartValue(f2);
        this.xAnimation.animateToFinalPosition(f);
        this.yAnimation.animateToFinalPosition(f2);
        tryIgnoreParentBounds();
    }

    public final void tryIgnoreParentBounds() {
        RecyclerView.ViewHolder viewHolder;
        View view;
        if ((!this.xAnimation.mRunning && !this.yAnimation.mRunning) || (viewHolder = this.viewHolder) == null || (view = viewHolder.itemView) == null) {
            return;
        }
        ParallelCOUIRecyclerView.Companion.ignoreParentBounds(view, true);
    }

    public final void updateLocation(float f, float f2) {
        float[] fArr = this.finalPosition;
        fArr[0] = f;
        fArr[1] = f2;
        this.xAnimation.animateToFinalPosition(f);
        this.yAnimation.animateToFinalPosition(f2);
        tryIgnoreParentBounds();
    }

    public final void updateStartLocation(float f, float f2) {
        this.xAnimation.setStartValue(f);
        this.yAnimation.setStartValue(f2);
    }

    public final void updateTranslation(Float f, Float f2) {
        View view;
        RecyclerView.ViewHolder viewHolder = this.viewHolder;
        if (viewHolder == null || (view = viewHolder.itemView) == null) {
            return;
        }
        updateTranslation(f != null ? f.floatValue() : view.getTranslationX(), f2 != null ? f2.floatValue() : view.getTranslationY(), view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void updateTranslation(float f, float f2, View view) {
        if (view instanceof IMultiAnimView) {
            IMultiAnimView iMultiAnimView = (IMultiAnimView) view;
            iMultiAnimView.setProperty(MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, f, DragAnimationHelper.TAG);
            iMultiAnimView.setProperty(MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, f2, DragAnimationHelper.TAG);
        } else {
            view.setTranslationX(f);
            view.setTranslationY(f2);
        }
    }
}
