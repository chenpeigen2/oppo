package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager;
import com.android.systemui.keyguard.quickaffordance.OplusKeyguardQuickAffordanceLegacySettingSyncerEx;
import com.android.systemui.util.settings.GlobalSettings;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.settings.KeyguardSettingUtil;
import com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardQuickAffordanceLegacySettingSyncerExImpl extends OplusKeyguardQuickAffordanceLegacySettingSyncerEx {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusKeyguardQuickAffordanceLegacySettingSyncer";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.quickaffordance.OplusKeyguardQuickAffordanceLegacySettingSyncerExImpl$startSyncLegacyData$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineDispatcher $backgroundDispatcher;
        final /* synthetic */ GlobalSettings $globalSettings;
        int label;
        final /* synthetic */ OplusKeyguardQuickAffordanceLegacySettingSyncerExImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.data.quickaffordance.OplusKeyguardQuickAffordanceLegacySettingSyncerExImpl$startSyncLegacyData$1$1, reason: invalid class name and collision with other inner class name */
        final class C07211 extends SuspendLambda implements Function2 {
            final /* synthetic */ GlobalSettings $globalSettings;
            int label;
            final /* synthetic */ OplusKeyguardQuickAffordanceLegacySettingSyncerExImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07211(GlobalSettings globalSettings, OplusKeyguardQuickAffordanceLegacySettingSyncerExImpl oplusKeyguardQuickAffordanceLegacySettingSyncerExImpl, Continuation continuation) {
                super(2, continuation);
                this.$globalSettings = globalSettings;
                this.this$0 = oplusKeyguardQuickAffordanceLegacySettingSyncerExImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C07211(this.$globalSettings, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07211) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                String string = this.$globalSettings.getString(KeyguardSettingUtil.SETTING_AFFORDANCE_LEFT);
                KeyguardVFXController$$ExternalSyntheticOutline0.m("oplus startSyncLegacyData oldAffordanceType: ", string, OplusKeyguardQuickAffordanceLegacySettingSyncerExImpl.TAG);
                if (string == null || string.length() == 0 || Intrinsics.areEqual(string, "-1")) {
                    return Unit.INSTANCE;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = KeyguardSettingUtil.Companion.settingsTypeToAffordanceId(string);
                if (Intrinsics.areEqual(string, "0")) {
                    AffordanceSqlHelper.Companion.getInstance().deleteStartSelection(this.this$0.getContext());
                } else {
                    AffordanceSqlHelper.Companion.getInstance().insertStartSelection(this.this$0.getContext(), str);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("oplus startSyncLegacyData: ", string, " -> ", str, " cost ");
                sbM.append(jCurrentTimeMillis2);
                KgdLogUtil.i(OplusKeyguardQuickAffordanceLegacySettingSyncerExImpl.TAG, sbM.toString());
                this.$globalSettings.putString(KeyguardSettingUtil.SETTING_AFFORDANCE_LEFT, "-1");
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CoroutineDispatcher coroutineDispatcher, GlobalSettings globalSettings, OplusKeyguardQuickAffordanceLegacySettingSyncerExImpl oplusKeyguardQuickAffordanceLegacySettingSyncerExImpl, Continuation continuation) {
            super(2, continuation);
            this.$backgroundDispatcher = coroutineDispatcher;
            this.$globalSettings = globalSettings;
            this.this$0 = oplusKeyguardQuickAffordanceLegacySettingSyncerExImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$backgroundDispatcher, this.$globalSettings, this.this$0, continuation);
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
                CoroutineDispatcher coroutineDispatcher = this.$backgroundDispatcher;
                C07211 c07211 = new C07211(this.$globalSettings, this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c07211, this) == coroutine_suspended) {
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

    public OplusKeyguardQuickAffordanceLegacySettingSyncerExImpl(Context context) {
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.keyguard.quickaffordance.OplusKeyguardQuickAffordanceLegacySettingSyncerEx
    public void startSyncLegacyData(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, GlobalSettings globalSettings, KeyguardQuickAffordanceLocalUserSelectionManager keyguardQuickAffordanceLocalUserSelectionManager) {
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(coroutineDispatcher, globalSettings, this, null), 3);
    }
}
