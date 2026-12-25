package com.android.systemui.screencapture.common.ui.viewmodel;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.graphics.Color;
import androidx.core.graphics.drawable.DrawableKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureAppContent;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppContentViewModel extends HydratedActivatable implements TargetViewModel {
    public final long backgroundColorOpaque;
    private final Context context;
    private final MutableState icon$delegate;
    private final Result<CharSequence> label;
    private final ScreenCaptureAppContent model;
    private final Result<Bitmap> thumbnail;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AppContentViewModel create(ScreenCaptureAppContent screenCaptureAppContent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.common.ui.viewmodel.AppContentViewModel$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.common.ui.viewmodel.AppContentViewModel$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AppContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AppContentViewModel appContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = appContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Exception {
                Icon icon;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                Drawable applicationIcon = null;
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                try {
                    icon = this.this$0.getModel().getIcon();
                } catch (Exception e) {
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                }
                Drawable drawableLoadDrawable = icon != null ? icon.loadDrawable(this.this$0.context) : null;
                if (drawableLoadDrawable == null) {
                    try {
                        applicationIcon = this.this$0.context.getPackageManager().getApplicationIcon(this.this$0.getModel().getPackageName());
                    } catch (Exception e2) {
                        if (e2 instanceof CancellationException) {
                            throw e2;
                        }
                    }
                    drawableLoadDrawable = applicationIcon;
                }
                AppContentViewModel appContentViewModel = this.this$0;
                appContentViewModel.setIcon(drawableLoadDrawable != null ? new Result(Result.m10817constructorimpl(DrawableKt.toBitmap$default(drawableLoadDrawable, 0, 0, 7))) : new Result(Result.m10817constructorimpl(ResultKt.createFailure(new IllegalStateException(FileProvider$$ExternalSyntheticOutline0.m("No icon available for ", appContentViewModel.getModel().getPackageName()))))));
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = AppContentViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return CoroutineTracingKt.launchTraced$default(coroutineScope, "AppContentViewModel#icon", null, null, new AnonymousClass1(AppContentViewModel.this, null), 6);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public AppContentViewModel(ScreenCaptureAppContent screenCaptureAppContent, Context context) {
        super(3, null, false);
        this.model = screenCaptureAppContent;
        this.context = context;
        this.icon$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.label = new Result<>(Result.m10817constructorimpl(getModel().getLabel()));
        Bitmap thumbnail = getModel().getThumbnail();
        this.thumbnail = new Result<>(thumbnail != null ? Result.m10817constructorimpl(thumbnail) : Result.m10817constructorimpl(ResultKt.createFailure(new IllegalStateException(KeyguardLogger$$ExternalSyntheticOutline0.m("No thumbnail for content ", getModel().getPackageName(), " ", getModel().getContentId())))));
        this.backgroundColorOpaque = Color.Companion.m3018getBlack0d7_KjU();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIcon(Result<Bitmap> result) {
        this.icon$delegate.setValue(result);
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel
    /* renamed from: getBackgroundColorOpaque-0d7_KjU, reason: not valid java name */
    public long mo6587getBackgroundColorOpaque0d7_KjU() {
        return this.backgroundColorOpaque;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel
    /* renamed from: getIcon-xLWZpok, reason: not valid java name */
    public Result<Bitmap> mo6588getIconxLWZpok() {
        return (Result) this.icon$delegate.getValue();
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel
    /* renamed from: getLabel-xLWZpok, reason: not valid java name */
    public Result<CharSequence> mo6589getLabelxLWZpok() {
        return this.label;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel
    /* renamed from: getThumbnail-xLWZpok, reason: not valid java name */
    public Result<Bitmap> mo6590getThumbnailxLWZpok() {
        return this.thumbnail;
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel
    public ScreenCaptureAppContent getModel() {
        return this.model;
    }
}
