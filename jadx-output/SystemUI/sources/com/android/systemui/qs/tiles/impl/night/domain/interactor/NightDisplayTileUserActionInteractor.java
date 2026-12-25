package com.android.systemui.qs.tiles.impl.night.domain.interactor;

import com.android.systemui.accessibility.data.repository.NightDisplayRepository;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NightDisplayTileUserActionInteractor implements QSTileUserActionInteractor {
    public static final Companion Companion = new Companion();
    private static final TileSpec spec = TileSpec.Companion.create("night");
    private final NightDisplayRepository nightDisplayRepository;
    private final QSTileLogger qsLogger;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final TileSpec getSpec() {
            return NightDisplayTileUserActionInteractor.spec;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileUserActionInteractor$handleInput$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NightDisplayTileUserActionInteractor.this.handleInput(null, this);
        }
    }

    public NightDisplayTileUserActionInteractor(NightDisplayRepository nightDisplayRepository, QSTileIntentUserInputHandler qSTileIntentUserInputHandler, QSTileLogger qSTileLogger) {
        this.nightDisplayRepository = nightDisplayRepository;
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
        this.qsLogger = qSTileLogger;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ae, code lost:
    
        if (r8.setNightDisplayActivated(r10, r2, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handleInput(com.android.systemui.qs.tiles.base.domain.model.QSTileInput r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileUserActionInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileUserActionInteractor$handleInput$1 r0 = (com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileUserActionInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileUserActionInteractor$handleInput$1 r0 = new com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileUserActionInteractor$handleInput$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L36
            java.lang.Object r8 = r0.L$1
            com.android.systemui.qs.tiles.base.domain.model.QSTileInput r8 = (com.android.systemui.qs.tiles.base.domain.model.QSTileInput) r8
            java.lang.Object r8 = r0.L$0
            com.android.systemui.qs.tiles.base.domain.model.QSTileInput r8 = (com.android.systemui.qs.tiles.base.domain.model.QSTileInput) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto Ld0
        L36:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L3c:
            int r9 = r0.I$0
            java.lang.Object r2 = r0.L$1
            com.android.systemui.qs.tiles.base.domain.model.QSTileInput r2 = (com.android.systemui.qs.tiles.base.domain.model.QSTileInput) r2
            java.lang.Object r3 = r0.L$0
            com.android.systemui.qs.tiles.base.domain.model.QSTileInput r3 = (com.android.systemui.qs.tiles.base.domain.model.QSTileInput) r3
            kotlin.ResultKt.throwOnFailure(r10)
            r6 = r9
            r9 = r2
            goto L7e
        L4c:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r10 = r9.getAction()
            boolean r2 = r10 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.Click
            r6 = 0
            if (r2 == 0) goto Lb1
            java.lang.Object r10 = r9.getData()
            com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel r10 = (com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel) r10
            boolean r10 = r10.isEnrolledInForcedNightDisplayAutoMode()
            if (r10 == 0) goto L88
            com.android.systemui.accessibility.data.repository.NightDisplayRepository r10 = r8.nightDisplayRepository
            android.os.UserHandle r2 = r9.getUser()
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r3
            r0.L$1 = r9
            r0.I$0 = r6
            r0.label = r5
            java.lang.Object r10 = r10.setNightDisplayAutoMode(r5, r2, r0)
            if (r10 != r1) goto L7d
            goto Lb0
        L7d:
            r3 = r9
        L7e:
            com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger r10 = r8.qsLogger
            com.android.systemui.qs.pipeline.shared.TileSpec r2 = com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileUserActionInteractor.spec
            java.lang.String r7 = "Enrolled in forced night display auto mode"
            r10.logInfo(r2, r7)
            goto L89
        L88:
            r3 = r9
        L89:
            com.android.systemui.accessibility.data.repository.NightDisplayRepository r8 = r8.nightDisplayRepository
            java.lang.Object r10 = r9.getData()
            com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel r10 = (com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel) r10
            boolean r10 = r10.isActivated()
            r10 = r10 ^ r5
            android.os.UserHandle r2 = r9.getUser()
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
            r0.L$0 = r3
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r9
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r8 = r8.setNightDisplayActivated(r10, r2, r0)
            if (r8 != r1) goto Ld0
        Lb0:
            return r1
        Lb1:
            boolean r0 = r10 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.LongClick
            if (r0 == 0) goto Lcc
            com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler r8 = r8.qsTileIntentUserActionHandler
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r9 = r9.getAction()
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction$LongClick r9 = (com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.LongClick) r9
            com.android.systemui.animation.Expandable r9 = r9.getExpandable()
            android.content.Intent r10 = new android.content.Intent
            java.lang.String r0 = "android.settings.NIGHT_DISPLAY_SETTINGS"
            r10.<init>(r0)
            r8.handle(r9, r10, r6)
            goto Ld0
        Lcc:
            boolean r8 = r10 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.ToggleClick
            if (r8 == 0) goto Ld3
        Ld0:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Ld3:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileUserActionInteractor.handleInput(com.android.systemui.qs.tiles.base.domain.model.QSTileInput, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
