package com.android.wm.shell.windowdecor.education;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.windowdecor.WindowManagerWrapper;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopWindowingEducationPromoController implements DisplayChangeController.OnDisplayChangingListener {
    private final AdditionalSystemViewContainer.Factory additionalSystemViewContainerFactory;
    private PhysicsAnimator<View> animator;
    private final CoroutineContext bgDispatcher;
    private final Context context;
    private final DisplayController displayController;
    private View educationView;
    private EducationPromoKeyguardChangeListener keyguardChangeListener;
    private AdditionalSystemViewContainer popupWindow;
    private final ShellController shellController;
    private final Lazy springConfig$delegate = LazyKt__LazyJVMKt.lazy(new DesktopWindowingEducationPromoController$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class EducationColorScheme {
        private final int container;
        private final int text;

        public EducationColorScheme(int i, int i2) {
            this.container = i;
            this.text = i2;
        }

        public static /* synthetic */ EducationColorScheme copy$default(EducationColorScheme educationColorScheme, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = educationColorScheme.container;
            }
            if ((i3 & 2) != 0) {
                i2 = educationColorScheme.text;
            }
            return educationColorScheme.copy(i, i2);
        }

        public final int component1() {
            return this.container;
        }

        public final int component2() {
            return this.text;
        }

        public final EducationColorScheme copy(int i, int i2) {
            return new EducationColorScheme(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EducationColorScheme)) {
                return false;
            }
            EducationColorScheme educationColorScheme = (EducationColorScheme) obj;
            return this.container == educationColorScheme.container && this.text == educationColorScheme.text;
        }

        public final int getContainer() {
            return this.container;
        }

        public final int getText() {
            return this.text;
        }

        public int hashCode() {
            return Integer.hashCode(this.text) + (Integer.hashCode(this.container) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("EducationColorScheme(container=", this.container, this.text, ", text=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class EducationPromoKeyguardChangeListener implements KeyguardChangeListener {
        public EducationPromoKeyguardChangeListener() {
        }

        @Override // com.android.wm.shell.sysui.KeyguardChangeListener
        public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
            if (z) {
                DesktopWindowingEducationPromoController.this.hideEducation();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class EducationViewConfig {
        private final EducationColorScheme educationColorScheme;
        private final int educationImage;
        private final String educationText;
        private final int heightId;
        private final Point viewGlobalCoordinates;
        private final int viewLayout;
        private final int widthId;

        public EducationViewConfig(int i, EducationColorScheme educationColorScheme, Point point, String str, int i2, int i3, int i4) {
            this.viewLayout = i;
            this.educationColorScheme = educationColorScheme;
            this.viewGlobalCoordinates = point;
            this.educationText = str;
            this.educationImage = i2;
            this.widthId = i3;
            this.heightId = i4;
        }

        public static /* synthetic */ EducationViewConfig copy$default(EducationViewConfig educationViewConfig, int i, EducationColorScheme educationColorScheme, Point point, String str, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = educationViewConfig.viewLayout;
            }
            if ((i5 & 2) != 0) {
                educationColorScheme = educationViewConfig.educationColorScheme;
            }
            if ((i5 & 4) != 0) {
                point = educationViewConfig.viewGlobalCoordinates;
            }
            if ((i5 & 8) != 0) {
                str = educationViewConfig.educationText;
            }
            if ((i5 & 16) != 0) {
                i2 = educationViewConfig.educationImage;
            }
            if ((i5 & 32) != 0) {
                i3 = educationViewConfig.widthId;
            }
            if ((i5 & 64) != 0) {
                i4 = educationViewConfig.heightId;
            }
            int i6 = i3;
            int i7 = i4;
            int i8 = i2;
            Point point2 = point;
            return educationViewConfig.copy(i, educationColorScheme, point2, str, i8, i6, i7);
        }

        public final int component1() {
            return this.viewLayout;
        }

        public final EducationColorScheme component2() {
            return this.educationColorScheme;
        }

        public final Point component3() {
            return this.viewGlobalCoordinates;
        }

        public final String component4() {
            return this.educationText;
        }

        public final int component5() {
            return this.educationImage;
        }

        public final int component6() {
            return this.widthId;
        }

        public final int component7() {
            return this.heightId;
        }

        public final EducationViewConfig copy(int i, EducationColorScheme educationColorScheme, Point point, String str, int i2, int i3, int i4) {
            return new EducationViewConfig(i, educationColorScheme, point, str, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EducationViewConfig)) {
                return false;
            }
            EducationViewConfig educationViewConfig = (EducationViewConfig) obj;
            return this.viewLayout == educationViewConfig.viewLayout && Intrinsics.areEqual(this.educationColorScheme, educationViewConfig.educationColorScheme) && Intrinsics.areEqual(this.viewGlobalCoordinates, educationViewConfig.viewGlobalCoordinates) && Intrinsics.areEqual(this.educationText, educationViewConfig.educationText) && this.educationImage == educationViewConfig.educationImage && this.widthId == educationViewConfig.widthId && this.heightId == educationViewConfig.heightId;
        }

        public final EducationColorScheme getEducationColorScheme() {
            return this.educationColorScheme;
        }

        public final int getEducationImage() {
            return this.educationImage;
        }

        public final String getEducationText() {
            return this.educationText;
        }

        public final int getHeightId() {
            return this.heightId;
        }

        public final Point getViewGlobalCoordinates() {
            return this.viewGlobalCoordinates;
        }

        public final int getViewLayout() {
            return this.viewLayout;
        }

        public final int getWidthId() {
            return this.widthId;
        }

        public int hashCode() {
            return Integer.hashCode(this.heightId) + MonoSpline$$ExternalSyntheticOutline0.m(this.widthId, MonoSpline$$ExternalSyntheticOutline0.m(this.educationImage, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.viewGlobalCoordinates.hashCode() + ((this.educationColorScheme.hashCode() + (Integer.hashCode(this.viewLayout) * 31)) * 31)) * 31, 31, this.educationText), 31), 31);
        }

        public String toString() {
            int i = this.viewLayout;
            EducationColorScheme educationColorScheme = this.educationColorScheme;
            Point point = this.viewGlobalCoordinates;
            String str = this.educationText;
            int i2 = this.educationImage;
            int i3 = this.widthId;
            int i4 = this.heightId;
            StringBuilder sb = new StringBuilder("EducationViewConfig(viewLayout=");
            sb.append(i);
            sb.append(", educationColorScheme=");
            sb.append(educationColorScheme);
            sb.append(", viewGlobalCoordinates=");
            sb.append(point);
            sb.append(", educationText=");
            sb.append(str);
            sb.append(", educationImage=");
            RectList$$ExternalSyntheticOutline0.m(i2, i3, ", widthId=", ", heightId=", sb);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(i4, ")", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$createEducationView$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DesktopWindowingEducationPromoController.this.createEducationView(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$showEducation$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C19181 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C19181(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DesktopWindowingEducationPromoController.this.showEducation(null, null, this);
        }
    }

    public DesktopWindowingEducationPromoController(Context context, AdditionalSystemViewContainer.Factory factory, DisplayController displayController, ShellController shellController, @ShellBackgroundThread CoroutineContext coroutineContext) {
        this.context = context;
        this.additionalSystemViewContainerFactory = factory;
        this.displayController = displayController;
        this.shellController = shellController;
        this.bgDispatcher = coroutineContext;
    }

    private final void animateHideEducationTransition(Function0 function0) {
        PhysicsAnimator<View> physicsAnimatorSpring;
        PhysicsAnimator<View> physicsAnimatorSpring2;
        PhysicsAnimator<View> physicsAnimatorSpring3;
        PhysicsAnimator<View> physicsAnimator = this.animator;
        if (physicsAnimator != null && (physicsAnimatorSpring = physicsAnimator.spring(DynamicAnimation.ALPHA, 0.0f)) != null && (physicsAnimatorSpring2 = physicsAnimatorSpring.spring(DynamicAnimation.SCALE_X, 0.0f)) != null && (physicsAnimatorSpring3 = physicsAnimatorSpring2.spring(DynamicAnimation.SCALE_Y, 0.0f)) != null) {
            physicsAnimatorSpring3.start();
        }
        function0.invoke();
    }

    private final void animateShowEducationTransition() {
        PhysicsAnimator<View> physicsAnimatorSpring;
        PhysicsAnimator<View> physicsAnimatorSpring2;
        PhysicsAnimator<View> physicsAnimatorSpring3;
        PhysicsAnimator<View> physicsAnimator = this.animator;
        if (physicsAnimator == null || (physicsAnimatorSpring = physicsAnimator.spring(DynamicAnimation.ALPHA, 1.0f)) == null || (physicsAnimatorSpring2 = physicsAnimatorSpring.spring(DynamicAnimation.SCALE_X, 1.0f)) == null || (physicsAnimatorSpring3 = physicsAnimatorSpring2.spring(DynamicAnimation.SCALE_Y, 1.0f)) == null) {
            return;
        }
        physicsAnimatorSpring3.start();
    }

    private final void cleanUp() {
        this.educationView = null;
        this.animator = null;
        AdditionalSystemViewContainer additionalSystemViewContainer = this.popupWindow;
        if (additionalSystemViewContainer != null) {
            additionalSystemViewContainer.releaseView();
        }
        this.popupWindow = null;
        this.displayController.removeDisplayChangingController(this);
    }

    private final PhysicsAnimator<View> createAnimator() {
        View view = this.educationView;
        if (view == null) {
            return null;
        }
        PhysicsAnimator<View> companion = PhysicsAnimator.Companion.getInstance(view);
        companion.setDefaultSpringConfig(getSpringConfig());
        return companion;
    }

    private final void createEducationPopupWindow(int i, Point point, int i2, int i3, View view) {
        this.popupWindow = this.additionalSystemViewContainerFactory.create(new WindowManagerWrapper((WindowManager) this.context.getSystemService(WindowManager.class)), i, point.x, point.y, i2, i3, 262152, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createEducationView(com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.EducationViewConfig r10, android.app.ActivityManager.RunningTaskInfo r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.createEducationView(com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$EducationViewConfig, android.app.ActivityManager$RunningTaskInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final PhysicsAnimator.SpringConfig getSpringConfig() {
        return (PhysicsAnimator.SpringConfig) this.springConfig$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideEducation() {
        DesktopWindowingEducationPromoController$$ExternalSyntheticLambda1 desktopWindowingEducationPromoController$$ExternalSyntheticLambda1 = new DesktopWindowingEducationPromoController$$ExternalSyntheticLambda1();
        desktopWindowingEducationPromoController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        animateHideEducationTransition(desktopWindowingEducationPromoController$$ExternalSyntheticLambda1);
        removeKeyguardChangeListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hideEducation$lambda$1(DesktopWindowingEducationPromoController desktopWindowingEducationPromoController) {
        desktopWindowingEducationPromoController.cleanUp();
        return Unit.INSTANCE;
    }

    private final int loadDimensionPixelSize(int i) {
        if (i == 0) {
            return 0;
        }
        return this.context.getResources().getDimensionPixelSize(i);
    }

    private final void removeKeyguardChangeListener() {
        EducationPromoKeyguardChangeListener educationPromoKeyguardChangeListener = this.keyguardChangeListener;
        if (educationPromoKeyguardChangeListener != null) {
            this.shellController.removeKeyguardChangeListener(educationPromoKeyguardChangeListener);
        }
        this.keyguardChangeListener = null;
    }

    private final void setEducationColorScheme(View view, EducationColorScheme educationColorScheme) {
        ((LinearLayout) view.requireViewById(R.id.education_container)).getBackground().setTint(educationColorScheme.getContainer());
        ((TextView) view.requireViewById(R.id.education_text)).setTextColor(educationColorScheme.getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhysicsAnimator.SpringConfig springConfig_delegate$lambda$0() {
        return new PhysicsAnimator.SpringConfig(1500.0f, 0.75f);
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (i2 % 2 == i3 % 2) {
            return;
        }
        hideEducation();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object showEducation(com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.EducationViewConfig r5, android.app.ActivityManager.RunningTaskInfo r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.C19181
            if (r0 == 0) goto L13
            r0 = r7
            com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$showEducation$1 r0 = (com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.C19181) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$showEducation$1 r0 = new com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$showEducation$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.L$2
            com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController r5 = (com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController) r5
            java.lang.Object r6 = r0.L$1
            android.app.ActivityManager$RunningTaskInfo r6 = (android.app.ActivityManager.RunningTaskInfo) r6
            java.lang.Object r6 = r0.L$0
            com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$EducationViewConfig r6 = (com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.EducationViewConfig) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5a
        L35:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            r4.hideEducation()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r7
            r0.L$2 = r4
            r0.label = r3
            java.lang.Object r7 = r4.createEducationView(r5, r6, r0)
            if (r7 != r1) goto L59
            return r1
        L59:
            r5 = r4
        L5a:
            android.view.View r7 = (android.view.View) r7
            r5.educationView = r7
            com.android.wm.shell.shared.animation.PhysicsAnimator r5 = r4.createAnimator()
            r4.animator = r5
            r4.animateShowEducationTransition()
            com.android.wm.shell.common.DisplayController r5 = r4.displayController
            r5.addDisplayChangingController(r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.showEducation(com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$EducationViewConfig, android.app.ActivityManager$RunningTaskInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
