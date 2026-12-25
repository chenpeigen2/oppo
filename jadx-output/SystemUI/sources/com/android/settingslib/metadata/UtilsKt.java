package com.android.settingslib.metadata;

import android.content.Context;
import android.content.Intent;
import com.oplus.compatui.FantasyWindowDBConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class UtilsKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.metadata.UtilsKt$usePreferenceHierarchyScope$1, reason: invalid class name */
    final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UtilsKt.usePreferenceHierarchyScope(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.metadata.UtilsKt$usePreferenceHierarchyScope$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, continuation);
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
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Function2 function2 = this.$block;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            Object objInvoke = function2.invoke(coroutineScope, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    public static final int getPreferenceIcon(PreferenceMetadata preferenceMetadata, Context context) {
        AsyncPreferenceMetadata asyncPreferenceMetadata = (AsyncPreferenceMetadata) preferenceMetadata;
        if (asyncPreferenceMetadata.getIcon() != 0) {
            return asyncPreferenceMetadata.getIcon();
        }
        return 0;
    }

    public static final CharSequence getPreferencePurpose(PreferenceMetadata preferenceMetadata, Context context) {
        return context.getString(((AsyncPreferenceMetadata) preferenceMetadata).getPurpose());
    }

    public static final CharSequence getPreferenceScreenTitle(PreferenceScreenMetadata preferenceScreenMetadata, Context context) {
        if (preferenceScreenMetadata.getScreenTitle() != 0) {
            return context.getString(preferenceScreenMetadata.getScreenTitle());
        }
        CharSequence charSequenceM5368getScreenTitle = preferenceScreenMetadata.m5368getScreenTitle();
        if (charSequenceM5368getScreenTitle == null) {
            return null;
        }
        return charSequenceM5368getScreenTitle;
    }

    public static final CharSequence getPreferenceSummary(PreferenceMetadata preferenceMetadata, Context context) {
        AsyncPreferenceMetadata asyncPreferenceMetadata = (AsyncPreferenceMetadata) preferenceMetadata;
        if (asyncPreferenceMetadata.getSummary() != 0) {
            return context.getText(asyncPreferenceMetadata.getSummary());
        }
        return null;
    }

    public static final CharSequence getPreferenceTitle(PreferenceMetadata preferenceMetadata, Context context) {
        AsyncPreferenceMetadata asyncPreferenceMetadata = (AsyncPreferenceMetadata) preferenceMetadata;
        if (asyncPreferenceMetadata.getTitle() != 0) {
            return context.getText(asyncPreferenceMetadata.getTitle());
        }
        return null;
    }

    public static final Intent getTrampolinedLaunchIntent(PreferenceScreenMetadata preferenceScreenMetadata, PreferenceMetadata preferenceMetadata) {
        Intent intentM = UtilsKt$$ExternalSyntheticOutline0.m("com.android.settings.action.LAUNCH_SETTINGS_PAGES", FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS);
        intentM.putExtra("screen_key", preferenceScreenMetadata.getKey());
        if ((preferenceMetadata != null ? ((AsyncPreferenceMetadata) preferenceMetadata).getKey() : null) != null) {
            intentM.putExtra(":settings:fragment_args_key", ((AsyncPreferenceMetadata) preferenceMetadata).getKey());
        }
        if (!CatalystFlagProviderFactory.INSTANCE.catalystUseKeyParameters()) {
            intentM.putExtra("screen_args", preferenceScreenMetadata.getArguments());
            return intentM;
        }
        ValidatedKeyParameters keyParameters = preferenceScreenMetadata.getKeyParameters();
        intentM.putExtra("screen_args", keyParameters != null ? keyParameters.toBundle() : null);
        return intentM;
    }

    public static final boolean isMetadataInUi(PreferenceMetadata preferenceMetadata, Context context) {
        return ArraysKt___ArraysKt.contains(((AsyncPreferenceMetadata) preferenceMetadata).tags(context), "metadata_in_ui");
    }

    public static final boolean isPreferenceIndexable(PreferenceMetadata preferenceMetadata, Context context) {
        return ((AsyncPreferenceMetadata) preferenceMetadata).getIndexable();
    }

    public static final boolean isUiOnlyPreference(PreferenceMetadata preferenceMetadata, Context context) {
        return ArraysKt___ArraysKt.contains(((AsyncPreferenceMetadata) preferenceMetadata).tags(context), "ui_only_preference");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object usePreferenceHierarchyScope(kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof com.android.settingslib.metadata.UtilsKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.settingslib.metadata.UtilsKt$usePreferenceHierarchyScope$1 r0 = (com.android.settingslib.metadata.UtilsKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.metadata.UtilsKt$usePreferenceHierarchyScope$1 r0 = new com.android.settingslib.metadata.UtilsKt$usePreferenceHierarchyScope$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            java.lang.Object r0 = r0.L$0
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L32
            goto L6b
        L32:
            r8 = move-exception
            goto L73
        L34:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r4
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getDefault()
            kotlinx.coroutines.CompletableJob r2 = kotlinx.coroutines.SupervisorKt.SupervisorJob(r4)
            kotlin.coroutines.CoroutineContext r8 = r8.plus(r2)
            kotlinx.coroutines.CoroutineScope r8 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r8)
            com.android.settingslib.metadata.UtilsKt$usePreferenceHierarchyScope$2 r2 = new com.android.settingslib.metadata.UtilsKt$usePreferenceHierarchyScope$2     // Catch: java.lang.Throwable -> L6f
            r2.<init>(r7, r4)     // Catch: java.lang.Throwable -> L6f
            r5 = 3
            kotlinx.coroutines.Deferred r2 = kotlinx.coroutines.BuildersKt.async$default(r8, r4, r5, r2)     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> L6f
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L6f
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L6f
            r0.label = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r7 = r2.await(r0)     // Catch: java.lang.Throwable -> L6f
            if (r7 != r1) goto L68
            return r1
        L68:
            r6 = r8
            r8 = r7
            r7 = r6
        L6b:
            kotlinx.coroutines.CoroutineScopeKt.cancel(r7, r4)
            return r8
        L6f:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L73:
            kotlinx.coroutines.CoroutineScopeKt.cancel(r7, r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.metadata.UtilsKt.usePreferenceHierarchyScope(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
