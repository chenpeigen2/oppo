package com.android.settingslib.satellite;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SatelliteDialogUtils {
    public static final String EXTRA_TYPE_OF_SATELLITE_WARNING_DIALOG = "extra_type_of_satellite_warning_dialog";
    public static final SatelliteDialogUtils INSTANCE = new SatelliteDialogUtils();
    public static final String TAG = "SatelliteDialogUtils";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.satellite.SatelliteDialogUtils$mayStartSatelliteWarningDialog$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $allowClick;
        final /* synthetic */ Context $context;
        final /* synthetic */ int $type;
        Object L$0;
        Object L$1;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.settingslib.satellite.SatelliteDialogUtils$mayStartSatelliteWarningDialog$1$1, reason: invalid class name and collision with other inner class name */
        final class C00701 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1 $allowClick;
            final /* synthetic */ Ref$BooleanRef $isSatelliteModeOn;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00701(Function1 function1, Ref$BooleanRef ref$BooleanRef, Continuation continuation) {
                super(2, continuation);
                this.$allowClick = function1;
                this.$isSatelliteModeOn = ref$BooleanRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00701(this.$allowClick, this.$isSatelliteModeOn, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00701) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.$allowClick.invoke(Boxing.boxBoolean(!this.$isSatelliteModeOn.element));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, int i, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$type = i;
            this.$allowClick = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$context, this.$type, this.$allowClick, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x00d5, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r10, r1, r9) != r0) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instructions count: 219
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.satellite.SatelliteDialogUtils.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Object access$requestIsSessionStarted(SatelliteDialogUtils satelliteDialogUtils, Context context, Continuation continuation) {
        satelliteDialogUtils.getClass();
        return BuildersKt.withContext(Dispatchers.getDefault(), new SatelliteDialogUtils$requestIsSessionStarted$2(context, null), continuation);
    }

    public static final Job mayStartSatelliteWarningDialog(Context context, CoroutineScope coroutineScope, int i, Function1 function1) {
        return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(context, i, function1, null), 3);
    }

    public static final Job mayStartSatelliteWarningDialog(Context context, LifecycleOwner lifecycleOwner, int i, Function1 function1) {
        return mayStartSatelliteWarningDialog(context, LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), i, function1);
    }
}
