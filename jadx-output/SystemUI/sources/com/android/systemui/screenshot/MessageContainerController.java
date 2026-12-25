package com.android.systemui.screenshot;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.UserHandle;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.constraintlayout.widget.Guideline;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.screenshot.message.ProfileMessageController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MessageContainerController {
    public static final Companion Companion = new Companion();
    private Animator animateOut;
    public ViewGroup container;
    public ViewGroup detectionNoticeView;
    public Guideline guideline;
    private final CoroutineScope mainScope;
    private final ProfileMessageController profileMessageController;
    private final ScreenshotDetectionController screenshotDetectionController;
    public ViewGroup workProfileFirstRunView;
    private final WorkProfileMessageController workProfileMessageController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.MessageContainerController$onScreenshotTaken$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ScreenshotData $screenshot;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ScreenshotData screenshotData, Continuation continuation) {
            super(2, continuation);
            this.$screenshot = screenshotData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MessageContainerController.this.new AnonymousClass1(this.$screenshot, continuation);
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
                ProfileMessageController profileMessageController = MessageContainerController.this.profileMessageController;
                UserHandle userHandle = this.$screenshot.getUserHandle();
                this.label = 1;
                obj = profileMessageController.onScreenshotTaken(userHandle, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            ProfileMessageController.ProfileFirstRunData profileFirstRunData = (ProfileMessageController.ProfileFirstRunData) obj;
            List<CharSequence> listMaybeNotifyOfScreenshot = MessageContainerController.this.screenshotDetectionController.maybeNotifyOfScreenshot(this.$screenshot);
            if (profileFirstRunData != null) {
                ViewGroup viewGroup = MessageContainerController.this.workProfileFirstRunView;
                if (viewGroup == null) {
                    viewGroup = null;
                }
                viewGroup.setVisibility(0);
                ViewGroup viewGroup2 = MessageContainerController.this.detectionNoticeView;
                if (viewGroup2 == null) {
                    viewGroup2 = null;
                }
                viewGroup2.setVisibility(8);
                ProfileMessageController profileMessageController2 = MessageContainerController.this.profileMessageController;
                MessageContainerController messageContainerController = MessageContainerController.this;
                ViewGroup viewGroup3 = messageContainerController.workProfileFirstRunView;
                ViewGroup viewGroup4 = viewGroup3 != null ? viewGroup3 : null;
                MessageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0 messageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0 = new MessageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0();
                messageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0.f$0 = messageContainerController;
                VarHandle.storeStoreFence();
                profileMessageController2.bindView(viewGroup4, profileFirstRunData, messageContainerController$onScreenshotTaken$1$$ExternalSyntheticLambda0);
                MessageContainerController.access$animateInMessageContainer(MessageContainerController.this);
            } else if (!listMaybeNotifyOfScreenshot.isEmpty()) {
                ViewGroup viewGroup5 = MessageContainerController.this.detectionNoticeView;
                if (viewGroup5 == null) {
                    viewGroup5 = null;
                }
                viewGroup5.setVisibility(0);
                ViewGroup viewGroup6 = MessageContainerController.this.workProfileFirstRunView;
                if (viewGroup6 == null) {
                    viewGroup6 = null;
                }
                viewGroup6.setVisibility(8);
                ScreenshotDetectionController screenshotDetectionController = MessageContainerController.this.screenshotDetectionController;
                ViewGroup viewGroup7 = MessageContainerController.this.detectionNoticeView;
                screenshotDetectionController.populateView(viewGroup7 != null ? viewGroup7 : null, listMaybeNotifyOfScreenshot);
                MessageContainerController.access$animateInMessageContainer(MessageContainerController.this);
            }
            return Unit.INSTANCE;
        }
    }

    public MessageContainerController(WorkProfileMessageController workProfileMessageController, ProfileMessageController profileMessageController, ScreenshotDetectionController screenshotDetectionController, CoroutineScope coroutineScope) {
        this.workProfileMessageController = workProfileMessageController;
        this.profileMessageController = profileMessageController;
        this.screenshotDetectionController = screenshotDetectionController;
        this.mainScope = coroutineScope;
    }

    public static final void access$animateInMessageContainer(MessageContainerController messageContainerController) {
        ViewGroup viewGroup = messageContainerController.container;
        if (viewGroup == null) {
            viewGroup = null;
        }
        if (viewGroup.getVisibility() == 0) {
            return;
        }
        ViewGroup viewGroup2 = messageContainerController.container;
        if (viewGroup2 == null) {
            viewGroup2 = null;
        }
        viewGroup2.setVisibility(0);
        ViewGroup viewGroup3 = messageContainerController.container;
        ViewTreeObserver viewTreeObserver = (viewGroup3 != null ? viewGroup3 : null).getViewTreeObserver();
        MessageContainerController$animateInMessageContainer$1 messageContainerController$animateInMessageContainer$1 = new MessageContainerController$animateInMessageContainer$1();
        messageContainerController$animateInMessageContainer$1.this$0 = messageContainerController;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnPreDrawListener(messageContainerController$animateInMessageContainer$1);
    }

    public static final void access$animateOutMessageContainer(final MessageContainerController messageContainerController) {
        if (messageContainerController.animateOut != null) {
            return;
        }
        Animator animator = messageContainerController.getAnimator(false);
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.screenshot.MessageContainerController$animateOutMessageContainer$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                super.onAnimationEnd(animator2);
                ViewGroup viewGroup = this.this$0.container;
                if (viewGroup == null) {
                    viewGroup = null;
                }
                viewGroup.setVisibility(8);
                this.this$0.animateOut = null;
            }
        });
        animator.start();
        messageContainerController.animateOut = animator;
    }

    public final Animator getAnimator(boolean z) {
        ViewGroup viewGroup = this.container;
        if (viewGroup == null) {
            viewGroup = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
        ViewGroup viewGroup2 = this.container;
        int height = (viewGroup2 != null ? viewGroup2 : null).getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        ValueAnimator valueAnimatorOfFloat = z ? ValueAnimator.ofFloat(0.0f, 1.0f) : ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        MessageContainerController$getAnimator$1$1 messageContainerController$getAnimator$1$1 = new MessageContainerController$getAnimator$1$1();
        messageContainerController$getAnimator$1$1.this$0 = this;
        messageContainerController$getAnimator$1$1.$offset = height;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(messageContainerController$getAnimator$1$1);
        return valueAnimatorOfFloat;
    }

    public final void onScreenshotTaken(ScreenshotData screenshotData) {
        CoroutineTracingKt.launchTraced$default(this.mainScope, null, null, null, new AnonymousClass1(screenshotData, null), 7);
    }

    public final void setView(ViewGroup viewGroup) {
        this.container = (ViewGroup) viewGroup.requireViewById(R.id.screenshot_message_container);
        this.guideline = (Guideline) viewGroup.requireViewById(R.id.guideline);
        ViewGroup viewGroup2 = this.container;
        if (viewGroup2 == null) {
            viewGroup2 = null;
        }
        this.workProfileFirstRunView = (ViewGroup) viewGroup2.requireViewById(R.id.work_profile_first_run);
        ViewGroup viewGroup3 = this.container;
        if (viewGroup3 == null) {
            viewGroup3 = null;
        }
        this.detectionNoticeView = (ViewGroup) viewGroup3.requireViewById(R.id.screenshot_detection_notice);
        ViewGroup viewGroup4 = this.container;
        if (viewGroup4 == null) {
            viewGroup4 = null;
        }
        viewGroup4.setVisibility(8);
        Guideline guideline = this.guideline;
        if (guideline == null) {
            guideline = null;
        }
        guideline.setGuidelineEnd(0);
        ViewGroup viewGroup5 = this.workProfileFirstRunView;
        if (viewGroup5 == null) {
            viewGroup5 = null;
        }
        viewGroup5.setVisibility(8);
        ViewGroup viewGroup6 = this.detectionNoticeView;
        (viewGroup6 != null ? viewGroup6 : null).setVisibility(8);
    }
}
