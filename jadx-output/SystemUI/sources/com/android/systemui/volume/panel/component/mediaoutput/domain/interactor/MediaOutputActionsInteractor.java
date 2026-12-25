package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.media.dialog.MediaSwitchingType;
import com.android.systemui.qs.panels.data.repository.QSPanelAppearanceRepository;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaOutputActionsInteractor {
    private final CoroutineScope coroutineScope;
    private final ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor;
    private final CoroutineDispatcher mainDispatcher;
    private final MediaOutputDialogManager mediaOutputDialogManager;
    private final QSPanelAppearanceRepository qsPanelAppearanceRepository;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputActionsInteractor$onBarClick$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        final /* synthetic */ MediaSwitchingType $mediaSwitchingType;
        final /* synthetic */ MediaOutputComponentModel $model;
        final /* synthetic */ MediaOutputActionsInteractor$onBarClick$onDialogEventListener$1 $onDialogEventListener;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ MediaOutputActionsInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MediaOutputComponentModel mediaOutputComponentModel, MediaOutputActionsInteractor mediaOutputActionsInteractor, Expandable expandable, MediaSwitchingType mediaSwitchingType, Continuation continuation) {
            super(2, continuation);
            this.$model = mediaOutputComponentModel;
            this.this$0 = mediaOutputActionsInteractor;
            this.$expandable = expandable;
            this.$mediaSwitchingType = mediaSwitchingType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$model, this.this$0, this.$expandable, this.$mediaSwitchingType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00c2, code lost:
        
            if (r2 == r1) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0110, code lost:
        
            if (r2 == r1) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0112, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instructions count: 278
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputActionsInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public MediaOutputActionsInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, UserTracker userTracker, MediaOutputDialogManager mediaOutputDialogManager, QSPanelAppearanceRepository qSPanelAppearanceRepository, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.coroutineScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.userTracker = userTracker;
        this.mediaOutputDialogManager = mediaOutputDialogManager;
        this.qsPanelAppearanceRepository = qSPanelAppearanceRepository;
        this.expandedAudioTileDetailsFeatureInteractor = expandedAudioTileDetailsFeatureInteractor;
    }

    public static final DialogTransitionAnimator.Controller access$dialogController(MediaOutputActionsInteractor mediaOutputActionsInteractor, Expandable expandable) {
        mediaOutputActionsInteractor.expandedAudioTileDetailsFeatureInteractor.getClass();
        return expandable.dialogTransitionController(new DialogCuj(58, MediaOutputDialogManager.INTERACTION_JANK_TAG));
    }

    public final void onBarClick(MediaOutputComponentModel mediaOutputComponentModel, Expandable expandable, MediaSwitchingType mediaSwitchingType) {
        this.expandedAudioTileDetailsFeatureInteractor.getClass();
        BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(mediaOutputComponentModel, this, expandable, mediaSwitchingType, null), 3);
    }
}
