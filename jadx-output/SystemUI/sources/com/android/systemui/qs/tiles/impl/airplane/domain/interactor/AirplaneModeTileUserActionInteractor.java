package com.android.systemui.qs.tiles.impl.airplane.domain.interactor;

import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AirplaneModeTileUserActionInteractor implements QSTileUserActionInteractor {
    private final AirplaneModeInteractor airplaneModeInteractor;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor$handleInput$1, reason: invalid class name */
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
            return AirplaneModeTileUserActionInteractor.this.handleInput(null, this);
        }
    }

    public AirplaneModeTileUserActionInteractor(AirplaneModeInteractor airplaneModeInteractor, QSTileIntentUserInputHandler qSTileIntentUserInputHandler) {
        this.airplaneModeInteractor = airplaneModeInteractor;
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handleInput(com.android.systemui.qs.tiles.base.domain.model.QSTileInput r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor$handleInput$1 r0 = (com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor$handleInput$1 r0 = new com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor$handleInput$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 != r5) goto L33
            java.lang.Object r8 = r0.L$1
            com.android.systemui.qs.tiles.base.domain.model.QSTileInput r8 = (com.android.systemui.qs.tiles.base.domain.model.QSTileInput) r8
            java.lang.Object r0 = r0.L$0
            com.android.systemui.qs.tiles.base.domain.model.QSTileInput r0 = (com.android.systemui.qs.tiles.base.domain.model.QSTileInput) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L62
        L33:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L39:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r9 = r8.getAction()
            boolean r2 = r9 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.Click
            if (r2 == 0) goto L87
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor r9 = r7.airplaneModeInteractor
            java.lang.Object r2 = r8.getData()
            com.android.systemui.qs.tiles.impl.airplane.domain.model.AirplaneModeTileModel r2 = (com.android.systemui.qs.tiles.impl.airplane.domain.model.AirplaneModeTileModel) r2
            boolean r2 = r2.isEnabled
            r2 = r2 ^ r5
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r6
            r0.L$1 = r8
            r0.I$0 = r4
            r0.label = r5
            java.lang.Object r9 = r9.setIsAirplaneMode(r2, r0)
            if (r9 != r1) goto L62
            return r1
        L62:
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor$SetResult r9 = (com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor.SetResult) r9
            int r9 = r9.ordinal()
            if (r9 == 0) goto La6
            if (r9 != r5) goto L83
            com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler r7 = r7.qsTileIntentUserActionHandler
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r8 = r8.getAction()
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction$Click r8 = (com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.Click) r8
            com.android.systemui.animation.Expandable r8 = r8.getExpandable()
            android.content.Intent r9 = new android.content.Intent
            java.lang.String r0 = "android.telephony.action.SHOW_NOTICE_ECM_BLOCK_OTHERS"
            r9.<init>(r0)
            r7.handle(r8, r9, r4)
            goto La6
        L83:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        L87:
            boolean r0 = r9 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.LongClick
            if (r0 == 0) goto La2
            com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler r7 = r7.qsTileIntentUserActionHandler
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r8 = r8.getAction()
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction$LongClick r8 = (com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.LongClick) r8
            com.android.systemui.animation.Expandable r8 = r8.getExpandable()
            android.content.Intent r9 = new android.content.Intent
            java.lang.String r0 = "android.settings.AIRPLANE_MODE_SETTINGS"
            r9.<init>(r0)
            r7.handle(r8, r9, r4)
            goto La6
        La2:
            boolean r7 = r9 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.ToggleClick
            if (r7 == 0) goto La9
        La6:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        La9:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.airplane.domain.interactor.AirplaneModeTileUserActionInteractor.handleInput(com.android.systemui.qs.tiles.base.domain.model.QSTileInput, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
