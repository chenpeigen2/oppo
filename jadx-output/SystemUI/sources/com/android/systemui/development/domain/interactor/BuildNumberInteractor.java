package com.android.systemui.development.domain.interactor;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.UserHandle;
import com.android.systemui.development.data.repository.DevelopmentSettingRepository;
import com.android.systemui.development.shared.model.BuildNumber;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.utils.UserScopedService;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BuildNumberInteractor {
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final StateFlow buildNumber;
    private final String buildText;
    private final String clipLabel;
    private final UserScopedService clipboardManagerProvider;
    private final String sceneContainerPrefix;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.development.domain.interactor.BuildNumberInteractor$copyBuildNumber$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BuildNumberInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ((ClipboardManager) BuildNumberInteractor.this.clipboardManagerProvider.forUser(BuildNumberInteractor.this.getCurrentUserHandle())).setPrimaryClip(ClipData.newPlainText(BuildNumberInteractor.this.clipLabel, BuildNumberInteractor.this.buildText));
            return Unit.INSTANCE;
        }
    }

    public BuildNumberInteractor(DevelopmentSettingRepository developmentSettingRepository, Resources resources, UserRepository userRepository, UserScopedService userScopedService, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) throws Resources.NotFoundException {
        this.userRepository = userRepository;
        this.clipboardManagerProvider = userScopedService;
        this.backgroundDispatcher = coroutineDispatcher;
        this.applicationScope = coroutineScope;
        Flow flowFlatMapConcat = FlowKt.flatMapConcat(userRepository.selectedUserInfo(), new BuildNumberInteractor$buildNumber$1(developmentSettingRepository, null));
        BuildNumberInteractor$special$$inlined$map$1 buildNumberInteractor$special$$inlined$map$1 = new BuildNumberInteractor$special$$inlined$map$1();
        buildNumberInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFlatMapConcat;
        buildNumberInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.buildNumber = FlowKt.stateIn(buildNumberInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
        this.sceneContainerPrefix = "";
        this.buildText = BuildNumber.m5704constructorimpl("" + resources.getString(R.string.config_defaultAmbientContextConsentComponent, Build.VERSION.RELEASE_OR_CODENAME, Build.ID));
        this.clipLabel = resources.getString(com.android.systemui.R.string.build_number_clip_data_label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserHandle getCurrentUserHandle() {
        return this.userRepository.getSelectedUserInfo().getUserHandle();
    }

    public final Object copyBuildNumber(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final StateFlow getBuildNumber() {
        return this.buildNumber;
    }

    public final String getSceneContainerPrefix() {
        return this.sceneContainerPrefix;
    }
}
