package com.android.systemui.screencapture.record.largescreen.ui;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts$OpenDocumentTree;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.screencapture.record.largescreen.domain.interactor.LargeScreenCaptureParametersInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DirectoryPickerActivity extends ComponentActivity {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DirectoryPickerActivity";
    private final LargeScreenCaptureParametersInteractor interactor;
    private final ScreenCaptureUiInteractor screenCaptureUiInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.DirectoryPickerActivity$onCreate$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements ActivityResultCallback {
        public /* synthetic */ DirectoryPickerActivity this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.DirectoryPickerActivity$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        final class C04011 extends SuspendLambda implements Function2 {
            final /* synthetic */ Uri $uri;
            int label;
            final /* synthetic */ DirectoryPickerActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04011(DirectoryPickerActivity directoryPickerActivity, Uri uri, Continuation continuation) {
                super(2, continuation);
                this.this$0 = directoryPickerActivity;
                this.$uri = uri;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04011(this.this$0, this.$uri, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04011) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LargeScreenCaptureParametersInteractor largeScreenCaptureParametersInteractor = this.this$0.interactor;
                    Uri uri = this.$uri;
                    this.label = 1;
                    if (largeScreenCaptureParametersInteractor.setCustomSaveLocation(uri, this) == coroutine_suspended) {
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

        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            Uri uri = (Uri) obj;
            DirectoryPickerActivity directoryPickerActivity = this.this$0;
            if (uri != null) {
                try {
                    directoryPickerActivity.getContentResolver().takePersistableUriPermission(uri, 3);
                    BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(directoryPickerActivity), null, null, new C04011(directoryPickerActivity, uri, null), 3);
                } catch (SecurityException e) {
                    Log.e(DirectoryPickerActivity.TAG, "Failed to take persistable URI permission for " + uri, e);
                }
            }
            directoryPickerActivity.finish();
        }
    }

    public DirectoryPickerActivity(LargeScreenCaptureParametersInteractor largeScreenCaptureParametersInteractor, ScreenCaptureUiInteractor screenCaptureUiInteractor) {
        this.interactor = largeScreenCaptureParametersInteractor;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityResultContract activityResultContracts$OpenDocumentTree = new ActivityResultContracts$OpenDocumentTree();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(activityResultContracts$OpenDocumentTree, anonymousClass1);
        if (bundle == null) {
            if (activityResultLauncherRegisterForActivityResult == null) {
                activityResultLauncherRegisterForActivityResult = null;
            }
            activityResultLauncherRegisterForActivityResult.launch(null, null);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.screenCaptureUiInteractor.show(new ScreenCaptureUiParameters.Record((ScreenCaptureUiParameters.Record.LargeScreenCaptureUiParameters) null), null);
    }
}
