package com.android.systemui.screenshot.ui.binder;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController;
import com.android.systemui.screenshot.ui.ScreenshotShelfView;
import com.android.systemui.screenshot.ui.SwipeGestureListener;
import com.android.systemui.screenshot.ui.viewmodel.AnimationState;
import com.android.systemui.screenshot.ui.viewmodel.PreviewAction;
import com.android.systemui.screenshot.ui.viewmodel.ScreenshotViewModel;
import com.android.systemui.util.ConvenienceExtensionsKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotShelfViewBinder {
    private final ActionButtonViewBinder buttonViewBinder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ LinearLayout $actionsContainer;
        final /* synthetic */ ImageView $badgeView;
        final /* synthetic */ LayoutInflater $layoutInflater;
        final /* synthetic */ View $previewBorder;
        final /* synthetic */ ImageView $previewView;
        final /* synthetic */ ImageView $previewViewBlur;
        final /* synthetic */ ImageView $scrollablePreview;
        final /* synthetic */ ImageView $scrollingScrim;
        final /* synthetic */ ScreenshotShelfView $view;
        final /* synthetic */ ScreenshotViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ScreenshotShelfViewBinder this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ LinearLayout $actionsContainer;
            final /* synthetic */ ImageView $badgeView;
            final /* synthetic */ LayoutInflater $layoutInflater;
            final /* synthetic */ View $previewBorder;
            final /* synthetic */ ImageView $previewView;
            final /* synthetic */ ImageView $previewViewBlur;
            final /* synthetic */ ImageView $scrollablePreview;
            final /* synthetic */ ImageView $scrollingScrim;
            final /* synthetic */ ScreenshotShelfView $view;
            final /* synthetic */ ScreenshotViewModel $viewModel;
            int label;
            final /* synthetic */ ScreenshotShelfViewBinder this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C04101 extends SuspendLambda implements Function2 {
                final /* synthetic */ LinearLayout $actionsContainer;
                final /* synthetic */ ImageView $badgeView;
                final /* synthetic */ LayoutInflater $layoutInflater;
                final /* synthetic */ View $previewBorder;
                final /* synthetic */ ImageView $previewView;
                final /* synthetic */ ImageView $previewViewBlur;
                final /* synthetic */ ImageView $scrollablePreview;
                final /* synthetic */ ImageView $scrollingScrim;
                final /* synthetic */ ScreenshotShelfView $view;
                final /* synthetic */ ScreenshotViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ ScreenshotShelfViewBinder this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$1, reason: invalid class name and collision with other inner class name */
                final class C04111 extends SuspendLambda implements Function2 {
                    final /* synthetic */ View $previewBorder;
                    final /* synthetic */ ImageView $previewView;
                    final /* synthetic */ ImageView $previewViewBlur;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;
                    final /* synthetic */ ScreenshotShelfViewBinder this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04111(ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ImageView imageView, ImageView imageView2, View view, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.this$0 = screenshotShelfViewBinder;
                        this.$previewView = imageView;
                        this.$previewViewBlur = imageView2;
                        this.$previewBorder = view;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C04111(this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04111) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow preview = this.$viewModel.getPreview();
                            ScreenshotShelfViewBinder screenshotShelfViewBinder = this.this$0;
                            ImageView imageView = this.$previewView;
                            ImageView imageView2 = this.$previewViewBlur;
                            View view = this.$previewBorder;
                            AnonymousClass7.C04161 c04161 = new AnonymousClass7.C04161(2);
                            c04161.this$0 = screenshotShelfViewBinder;
                            c04161.$viewModel = imageView;
                            c04161.$view = imageView2;
                            c04161.$layoutInflater = view;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (preview.collect(c04161, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        Regex$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$2, reason: invalid class name and collision with other inner class name */
                final class C04122 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $scrollingScrim;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$2$1, reason: invalid class name and collision with other inner class name */
                    public final class C04131 implements FlowCollector {
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ ImageView $scrollingScrim;

                        public /* synthetic */ C04131(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            switch (this.$r8$classId) {
                                case 0:
                                    Bitmap bitmap = (Bitmap) obj;
                                    ImageView imageView = this.$scrollingScrim;
                                    if (bitmap != null) {
                                        imageView.setImageBitmap(bitmap);
                                        this.$scrollingScrim.setVisibility(0);
                                    } else {
                                        imageView.setVisibility(8);
                                    }
                                    break;
                                case 1:
                                    Drawable drawable = (Drawable) obj;
                                    this.$scrollingScrim.setImageDrawable(drawable);
                                    this.$scrollingScrim.setVisibility(drawable != null ? 0 : 8);
                                    break;
                                default:
                                    PreviewAction previewAction = (PreviewAction) obj;
                                    ImageView imageView2 = this.$scrollingScrim;
                                    ScreenshotShelfViewBinder$bind$2$1$1$5$1$1 screenshotShelfViewBinder$bind$2$1$1$5$1$1 = new ScreenshotShelfViewBinder$bind$2$1$1$5$1$1();
                                    screenshotShelfViewBinder$bind$2$1$1$5$1$1.$action = previewAction;
                                    VarHandle.storeStoreFence();
                                    imageView2.setOnClickListener(screenshotShelfViewBinder$bind$2$1$1$5$1$1);
                                    this.$scrollingScrim.setContentDescription(previewAction != null ? previewAction.getContentDescription() : null);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04122(ScreenshotViewModel screenshotViewModel, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.$scrollingScrim = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C04122(this.$viewModel, this.$scrollingScrim, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04122) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow scrollingScrim = this.$viewModel.getScrollingScrim();
                            ImageView imageView = this.$scrollingScrim;
                            C04131 c04131 = new C04131(0);
                            c04131.$scrollingScrim = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (scrollingScrim.collect(c04131, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        Regex$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$3, reason: invalid class name */
                final class AnonymousClass3 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $scrollablePreview;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;
                    final /* synthetic */ ScreenshotShelfViewBinder this$0;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$3$1, reason: invalid class name and collision with other inner class name */
                    public final class C04141 implements FlowCollector {
                        public /* synthetic */ ImageView $scrollablePreview;
                        public /* synthetic */ ScreenshotViewModel $viewModel;
                        public /* synthetic */ ScreenshotShelfViewBinder this$0;

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            if (((Rect) obj) != null) {
                                ScreenshotShelfViewBinder screenshotShelfViewBinder = this.this$0;
                                ImageView imageView = this.$scrollablePreview;
                                Bitmap bitmap = (Bitmap) this.$viewModel.getPreview().getValue();
                                screenshotShelfViewBinder.getClass();
                                if (bitmap != null) {
                                    float dimensionPixelSize = imageView.getResources().getDimensionPixelSize(R.dimen.overlay_x_scale) / (imageView.getResources().getConfiguration().orientation == 1 ? bitmap.getWidth() : bitmap.getHeight());
                                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                                    layoutParams.width = (int) (r6.width() * dimensionPixelSize);
                                    layoutParams.height = (int) (r6.height() * dimensionPixelSize);
                                    Matrix matrix = new Matrix();
                                    matrix.setScale(dimensionPixelSize, dimensionPixelSize);
                                    matrix.postTranslate((-r6.left) * dimensionPixelSize, (-r6.top) * dimensionPixelSize);
                                    imageView.setTranslationX((imageView.getLayoutDirection() == 0 ? r6.left : r6.right - ((View) imageView.getParent()).getWidth()) * dimensionPixelSize);
                                    imageView.setTranslationY(dimensionPixelSize * r6.top);
                                    imageView.setImageMatrix(matrix);
                                    imageView.setImageBitmap(bitmap);
                                    imageView.setVisibility(0);
                                }
                            } else {
                                this.$scrollablePreview.setVisibility(8);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.this$0 = screenshotShelfViewBinder;
                        this.$scrollablePreview = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass3(this.$viewModel, this.this$0, this.$scrollablePreview, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow scrollableRect = this.$viewModel.getScrollableRect();
                            ScreenshotShelfViewBinder screenshotShelfViewBinder = this.this$0;
                            ImageView imageView = this.$scrollablePreview;
                            ScreenshotViewModel screenshotViewModel = this.$viewModel;
                            C04141 c04141 = new C04141();
                            c04141.this$0 = screenshotShelfViewBinder;
                            c04141.$scrollablePreview = imageView;
                            c04141.$viewModel = screenshotViewModel;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (scrollableRect.collect(c04141, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        Regex$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$4, reason: invalid class name */
                final class AnonymousClass4 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $badgeView;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(ScreenshotViewModel screenshotViewModel, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.$badgeView = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass4(this.$viewModel, this.$badgeView, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow badge = this.$viewModel.getBadge();
                            ImageView imageView = this.$badgeView;
                            C04122.C04131 c04131 = new C04122.C04131(i2);
                            c04131.$scrollingScrim = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (badge.collect(c04131, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        Regex$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$5, reason: invalid class name */
                final class AnonymousClass5 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $previewView;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass5(ScreenshotViewModel screenshotViewModel, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.$previewView = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass5(this.$viewModel, this.$previewView, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow previewAction = this.$viewModel.getPreviewAction();
                            ImageView imageView = this.$previewView;
                            C04122.C04131 c04131 = new C04122.C04131(2);
                            c04131.$scrollingScrim = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (previewAction.collect(c04131, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        Regex$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$6, reason: invalid class name */
                final class AnonymousClass6 extends SuspendLambda implements Function2 {
                    final /* synthetic */ LinearLayout $actionsContainer;
                    final /* synthetic */ ImageView $previewView;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$6$1, reason: invalid class name and collision with other inner class name */
                    public final class C04151 implements FlowCollector {
                        public /* synthetic */ LinearLayout $actionsContainer;
                        public /* synthetic */ ImageView $previewView;

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            boolean z = !((Boolean) obj).booleanValue();
                            this.$previewView.setClickable(z);
                            Iterator<Object> it = ConvenienceExtensionsKt.getChildren(this.$actionsContainer).iterator();
                            while (it.hasNext()) {
                                ((View) it.next()).setClickable(z);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass6(ScreenshotViewModel screenshotViewModel, ImageView imageView, LinearLayout linearLayout, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.$previewView = imageView;
                        this.$actionsContainer = linearLayout;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass6(this.$viewModel, this.$previewView, this.$actionsContainer, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow stateFlowIsAnimating = this.$viewModel.isAnimating();
                            ImageView imageView = this.$previewView;
                            LinearLayout linearLayout = this.$actionsContainer;
                            C04151 c04151 = new C04151();
                            c04151.$previewView = imageView;
                            c04151.$actionsContainer = linearLayout;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (stateFlowIsAnimating.collect(c04151, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        Regex$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$7, reason: invalid class name */
                final class AnonymousClass7 extends SuspendLambda implements Function2 {
                    final /* synthetic */ LayoutInflater $layoutInflater;
                    final /* synthetic */ ScreenshotShelfView $view;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;
                    final /* synthetic */ ScreenshotShelfViewBinder this$0;

                    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                    /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$7$1, reason: invalid class name and collision with other inner class name */
                    public final class C04161 implements FlowCollector {
                        public /* synthetic */ Object $layoutInflater;
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ Object $view;
                        public /* synthetic */ Object $viewModel;
                        public /* synthetic */ ScreenshotShelfViewBinder this$0;

                        public /* synthetic */ C04161(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                            switch (this.$r8$classId) {
                                case 0:
                                    ScreenshotShelfViewBinder.access$updateActions(this.this$0, (List) obj, (AnimationState) ((ScreenshotViewModel) this.$viewModel).getAnimationState().getValue(), (ScreenshotShelfView) this.$view, (LayoutInflater) this.$layoutInflater);
                                    break;
                                case 1:
                                    ScreenshotShelfViewBinder.access$updateActions(this.this$0, (List) ((ScreenshotViewModel) this.$viewModel).getActions().getValue(), (AnimationState) obj, (ScreenshotShelfView) this.$view, (LayoutInflater) this.$layoutInflater);
                                    break;
                                default:
                                    Bitmap bitmap = (Bitmap) obj;
                                    ScreenshotShelfViewBinder screenshotShelfViewBinder = this.this$0;
                                    ImageView imageView = (ImageView) this.$viewModel;
                                    if (bitmap != null) {
                                        ScreenshotShelfViewBinder.access$setScreenshotBitmap(screenshotShelfViewBinder, imageView, bitmap);
                                        ScreenshotShelfViewBinder.access$setScreenshotBitmap(screenshotShelfViewBinder, (ImageView) this.$view, bitmap);
                                        ((ImageView) this.$viewModel).setVisibility(0);
                                        ((View) this.$layoutInflater).setVisibility(0);
                                    } else {
                                        imageView.setVisibility(8);
                                        ((View) this.$layoutInflater).setVisibility(8);
                                    }
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass7(ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ScreenshotShelfView screenshotShelfView, LayoutInflater layoutInflater, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.this$0 = screenshotShelfViewBinder;
                        this.$view = screenshotShelfView;
                        this.$layoutInflater = layoutInflater;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass7(this.$viewModel, this.this$0, this.$view, this.$layoutInflater, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow actions = this.$viewModel.getActions();
                            ScreenshotShelfViewBinder screenshotShelfViewBinder = this.this$0;
                            ScreenshotViewModel screenshotViewModel = this.$viewModel;
                            ScreenshotShelfView screenshotShelfView = this.$view;
                            LayoutInflater layoutInflater = this.$layoutInflater;
                            C04161 c04161 = new C04161(0);
                            c04161.this$0 = screenshotShelfViewBinder;
                            c04161.$viewModel = screenshotViewModel;
                            c04161.$view = screenshotShelfView;
                            c04161.$layoutInflater = layoutInflater;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (actions.collect(c04161, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        Regex$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                }

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$bind$2$1$1$8, reason: invalid class name */
                final class AnonymousClass8 extends SuspendLambda implements Function2 {
                    final /* synthetic */ LayoutInflater $layoutInflater;
                    final /* synthetic */ ScreenshotShelfView $view;
                    final /* synthetic */ ScreenshotViewModel $viewModel;
                    int label;
                    final /* synthetic */ ScreenshotShelfViewBinder this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass8(ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ScreenshotShelfView screenshotShelfView, LayoutInflater layoutInflater, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = screenshotViewModel;
                        this.this$0 = screenshotShelfViewBinder;
                        this.$view = screenshotShelfView;
                        this.$layoutInflater = layoutInflater;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass8(this.$viewModel, this.this$0, this.$view, this.$layoutInflater, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow animationState = this.$viewModel.getAnimationState();
                            ScreenshotShelfViewBinder screenshotShelfViewBinder = this.this$0;
                            ScreenshotViewModel screenshotViewModel = this.$viewModel;
                            ScreenshotShelfView screenshotShelfView = this.$view;
                            LayoutInflater layoutInflater = this.$layoutInflater;
                            AnonymousClass7.C04161 c04161 = new AnonymousClass7.C04161(i2);
                            c04161.this$0 = screenshotShelfViewBinder;
                            c04161.$viewModel = screenshotViewModel;
                            c04161.$view = screenshotShelfView;
                            c04161.$layoutInflater = layoutInflater;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (animationState.collect(c04161, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        Regex$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04101(ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ImageView imageView, ImageView imageView2, View view, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, ScreenshotShelfView screenshotShelfView, LayoutInflater layoutInflater, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = screenshotViewModel;
                    this.this$0 = screenshotShelfViewBinder;
                    this.$previewView = imageView;
                    this.$previewViewBlur = imageView2;
                    this.$previewBorder = view;
                    this.$scrollingScrim = imageView3;
                    this.$scrollablePreview = imageView4;
                    this.$badgeView = imageView5;
                    this.$actionsContainer = linearLayout;
                    this.$view = screenshotShelfView;
                    this.$layoutInflater = layoutInflater;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C04101 c04101 = new C04101(this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, this.$scrollingScrim, this.$scrollablePreview, this.$badgeView, this.$actionsContainer, this.$view, this.$layoutInflater, continuation);
                    c04101.L$0 = obj;
                    return c04101;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C04101) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04111(this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04122(this.$viewModel, this.$scrollingScrim, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.this$0, this.$scrollablePreview, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$viewModel, this.$badgeView, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$previewView, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.$viewModel, this.$previewView, this.$actionsContainer, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.$viewModel, this.this$0, this.$view, this.$layoutInflater, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(this.$viewModel, this.this$0, this.$view, this.$layoutInflater, null), 7);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(LifecycleOwner lifecycleOwner, ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ImageView imageView, ImageView imageView2, View view, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, ScreenshotShelfView screenshotShelfView, LayoutInflater layoutInflater, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$viewModel = screenshotViewModel;
                this.this$0 = screenshotShelfViewBinder;
                this.$previewView = imageView;
                this.$previewViewBlur = imageView2;
                this.$previewBorder = view;
                this.$scrollingScrim = imageView3;
                this.$scrollablePreview = imageView4;
                this.$badgeView = imageView5;
                this.$actionsContainer = linearLayout;
                this.$view = screenshotShelfView;
                this.$layoutInflater = layoutInflater;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$$this$repeatWhenAttached, this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, this.$scrollingScrim, this.$scrollablePreview, this.$badgeView, this.$actionsContainer, this.$view, this.$layoutInflater, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    C04101 c04101 = new C04101(this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, this.$scrollingScrim, this.$scrollablePreview, this.$badgeView, this.$actionsContainer, this.$view, this.$layoutInflater, null);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c04101, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ScreenshotViewModel screenshotViewModel, ScreenshotShelfViewBinder screenshotShelfViewBinder, ImageView imageView, ImageView imageView2, View view, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, ScreenshotShelfView screenshotShelfView, LayoutInflater layoutInflater, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = screenshotViewModel;
            this.this$0 = screenshotShelfViewBinder;
            this.$previewView = imageView;
            this.$previewViewBlur = imageView2;
            this.$previewBorder = view;
            this.$scrollingScrim = imageView3;
            this.$scrollablePreview = imageView4;
            this.$badgeView = imageView5;
            this.$actionsContainer = linearLayout;
            this.$view = screenshotShelfView;
            this.$layoutInflater = layoutInflater;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, this.$scrollingScrim, this.$scrollablePreview, this.$badgeView, this.$actionsContainer, this.$view, this.$layoutInflater, (Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new AnonymousClass1(lifecycleOwner, this.$viewModel, this.this$0, this.$previewView, this.$previewViewBlur, this.$previewBorder, this.$scrollingScrim, this.$scrollablePreview, this.$badgeView, this.$actionsContainer, this.$view, this.$layoutInflater, null), 7);
            return Unit.INSTANCE;
        }
    }

    public ScreenshotShelfViewBinder(ActionButtonViewBinder actionButtonViewBinder) {
        this.buttonViewBinder = actionButtonViewBinder;
    }

    public static final void access$setScreenshotBitmap(ScreenshotShelfViewBinder screenshotShelfViewBinder, ImageView imageView, Bitmap bitmap) throws Resources.NotFoundException {
        screenshotShelfViewBinder.getClass();
        imageView.setImageBitmap(bitmap);
        boolean z = bitmap.getWidth() < bitmap.getHeight();
        int dimensionPixelSize = imageView.getResources().getDimensionPixelSize(R.dimen.overlay_x_scale);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (z) {
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = -2;
            imageView.setScaleType(ImageView.ScaleType.FIT_START);
        } else {
            layoutParams.width = -2;
            layoutParams.height = dimensionPixelSize;
            imageView.setScaleType(ImageView.ScaleType.FIT_END);
        }
        imageView.setLayoutParams(layoutParams);
        imageView.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$updateActions(com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder r7, java.util.List r8, com.android.systemui.screenshot.ui.viewmodel.AnimationState r9, com.android.systemui.screenshot.ui.ScreenshotShelfView r10, android.view.LayoutInflater r11) throws android.content.res.Resources.NotFoundException {
        /*
            r7.getClass()
            r0 = 2131365051(0x7f0a0cbb, float:1.8349956E38)
            android.view.View r0 = r10.requireViewById(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r8 = r8.iterator()
        L17:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r8.next()
            r3 = r2
            com.android.systemui.screenshot.ui.viewmodel.ActionButtonViewModel r3 = (com.android.systemui.screenshot.ui.viewmodel.ActionButtonViewModel) r3
            boolean r4 = r3.getVisible()
            if (r4 == 0) goto L17
            com.android.systemui.screenshot.ui.viewmodel.AnimationState r4 = com.android.systemui.screenshot.ui.viewmodel.AnimationState.ENTRANCE_COMPLETE
            if (r9 == r4) goto L38
            com.android.systemui.screenshot.ui.viewmodel.AnimationState r4 = com.android.systemui.screenshot.ui.viewmodel.AnimationState.ENTRANCE_REVEAL
            if (r9 == r4) goto L38
            boolean r3 = r3.getShowDuringEntrance()
            if (r3 == 0) goto L17
        L38:
            r1.add(r2)
            goto L17
        L3c:
            boolean r8 = r1.isEmpty()
            r9 = 0
            if (r8 != 0) goto L4d
            r8 = 2131361975(0x7f0a00b7, float:1.8343718E38)
            android.view.View r8 = r10.requireViewById(r8)
            r8.setVisibility(r9)
        L4d:
            java.util.ArrayList r8 = new java.util.ArrayList
            r10 = 10
            int r10 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r1, r10)
            r8.<init>(r10)
            int r10 = r1.size()
            r2 = r9
        L5d:
            if (r2 >= r10) goto L73
            java.lang.Object r3 = r1.get(r2)
            int r2 = r2 + 1
            com.android.systemui.screenshot.ui.viewmodel.ActionButtonViewModel r3 = (com.android.systemui.screenshot.ui.viewmodel.ActionButtonViewModel) r3
            int r3 = r3.getId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r8.add(r3)
            goto L5d
        L73:
            kotlin.sequences.Sequence r10 = com.android.systemui.util.ConvenienceExtensionsKt.getChildren(r0)
            java.util.List r10 = kotlin.sequences.SequencesKt___SequencesKt.toList(r10)
            java.util.Iterator r10 = r10.iterator()
        L7f:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L99
            java.lang.Object r2 = r10.next()
            android.view.View r2 = (android.view.View) r2
            java.lang.Object r3 = r2.getTag()
            boolean r3 = kotlin.collections.CollectionsKt___CollectionsKt.contains(r8, r3)
            if (r3 != 0) goto L7f
            r0.removeView(r2)
            goto L7f
        L99:
            java.util.Iterator r8 = r1.iterator()
            r10 = r9
        L9e:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto Le1
            int r1 = r10 + 1
            java.lang.Object r2 = r8.next()
            com.android.systemui.screenshot.ui.viewmodel.ActionButtonViewModel r2 = (com.android.systemui.screenshot.ui.viewmodel.ActionButtonViewModel) r2
            android.view.View r3 = r0.getChildAt(r10)
            if (r3 == 0) goto Lcd
            int r4 = r2.getId()
            java.lang.Object r5 = r3.getTag()
            boolean r6 = r5 instanceof java.lang.Integer
            if (r6 != 0) goto Lbf
            goto Lcd
        Lbf:
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            if (r4 != r5) goto Lcd
            com.android.systemui.screenshot.ui.binder.ActionButtonViewBinder r10 = r7.buttonViewBinder
            r10.bind(r3, r2)
            goto Ldf
        Lcd:
            r3 = 2131559664(0x7f0d04f0, float:1.8744678E38)
            android.view.View r3 = r11.inflate(r3, r0, r9)
            r0.addView(r3, r10)
            com.android.systemui.screenshot.ui.binder.ActionButtonViewBinder r10 = r7.buttonViewBinder
            r3.getClass()
            r10.bind(r3, r2)
        Ldf:
            r10 = r1
            goto L9e
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder.access$updateActions(com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder, java.util.List, com.android.systemui.screenshot.ui.viewmodel.AnimationState, com.android.systemui.screenshot.ui.ScreenshotShelfView, android.view.LayoutInflater):void");
    }

    public final void bind(ScreenshotShelfView screenshotShelfView, ScreenshotViewModel screenshotViewModel, ScreenshotAnimationController screenshotAnimationController, LayoutInflater layoutInflater, Function2 function2, Function0 function0) {
        ScreenshotShelfViewBinder$$ExternalSyntheticLambda0 screenshotShelfViewBinder$$ExternalSyntheticLambda0 = new ScreenshotShelfViewBinder$$ExternalSyntheticLambda0(0);
        screenshotShelfViewBinder$$ExternalSyntheticLambda0.f$0 = function2;
        VarHandle.storeStoreFence();
        ScreenshotShelfViewBinder$$ExternalSyntheticLambda1 screenshotShelfViewBinder$$ExternalSyntheticLambda1 = new ScreenshotShelfViewBinder$$ExternalSyntheticLambda1();
        screenshotShelfViewBinder$$ExternalSyntheticLambda1.f$0 = screenshotAnimationController;
        VarHandle.storeStoreFence();
        SwipeGestureListener swipeGestureListener = new SwipeGestureListener(screenshotShelfView, screenshotShelfViewBinder$$ExternalSyntheticLambda0, screenshotShelfViewBinder$$ExternalSyntheticLambda1);
        ScreenshotShelfViewBinder$$ExternalSyntheticLambda0 screenshotShelfViewBinder$$ExternalSyntheticLambda02 = new ScreenshotShelfViewBinder$$ExternalSyntheticLambda0(1);
        screenshotShelfViewBinder$$ExternalSyntheticLambda02.f$0 = swipeGestureListener;
        VarHandle.storeStoreFence();
        screenshotShelfView.setOnTouchInterceptListener(screenshotShelfViewBinder$$ExternalSyntheticLambda02);
        screenshotShelfView.setUserInteractionCallback(function0);
        ImageView imageView = (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_preview);
        ImageView imageView2 = (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_preview_blur);
        View viewRequireViewById = screenshotShelfView.requireViewById(R.id.screenshot_preview_border);
        imageView.setClipToOutline(true);
        imageView2.setClipToOutline(true);
        LinearLayout linearLayout = (LinearLayout) screenshotShelfView.requireViewById(R.id.screenshot_actions);
        RepeatWhenAttachedKt.repeatWhenAttached$default(screenshotShelfView, Dispatchers.getMain().getImmediate(), new AnonymousClass2(screenshotViewModel, this, imageView, imageView2, viewRequireViewById, (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_scrolling_scrim), (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_scrollable_preview), (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_badge), linearLayout, screenshotShelfView, layoutInflater, null), 2);
    }
}
