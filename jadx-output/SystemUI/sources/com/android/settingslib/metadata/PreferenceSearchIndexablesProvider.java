package com.android.settingslib.metadata;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.MatrixCursor;
import android.os.SystemClock;
import android.provider.SearchIndexablesContract;
import android.provider.SearchIndexablesProvider;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PreferenceSearchIndexablesProvider extends SearchIndexablesProvider {
    public static final Companion Companion = new Companion();
    private static final String PREFIX = "CS:";
    private static final String TAG = "CatalystSearch";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getHighlightKey(String str) {
            return (str == null || !StringsKt__StringsJVMKt.startsWith(str, PreferenceSearchIndexablesProvider.PREFIX, false)) ? str : str.substring(StringsKt__StringsKt.lastIndexOf$default(str, '/') + 1);
        }

        public final String getScreenKey(String str) {
            return (str == null || !StringsKt__StringsJVMKt.startsWith(str, PreferenceSearchIndexablesProvider.PREFIX, false)) ? str : str.substring(3, StringsKt__StringsKt.lastIndexOf$default(str, '/'));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.metadata.PreferenceSearchIndexablesProvider$queryDynamicRawData$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Context $context;
        final /* synthetic */ MatrixCursor $cursor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, MatrixCursor matrixCursor, Continuation continuation) {
            super(3, continuation);
            this.$context = context;
            this.$cursor = matrixCursor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            if (obj != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            AnonymousClass1 anonymousClass1 = PreferenceSearchIndexablesProvider.this.new AnonymousClass1(this.$context, this.$cursor, (Continuation) obj3);
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = (CoroutineScope) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (this.L$0 != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PreferenceSearchIndexablesProvider.this.getIndexableTitle((PreferenceScreenMetadata) null, this.$context);
                throw null;
            }
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.metadata.PreferenceSearchIndexablesProvider$queryRawData$1, reason: invalid class name and case insensitive filesystem */
    final class C11711 extends SuspendLambda implements Function3 {
        final /* synthetic */ Context $context;
        final /* synthetic */ MatrixCursor $cursor;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11711(Context context, MatrixCursor matrixCursor, Continuation continuation) {
            super(3, continuation);
            this.$context = context;
            this.$cursor = matrixCursor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            if (obj != null) {
                throw new ClassCastException();
            }
            C11711 c11711 = PreferenceSearchIndexablesProvider.this.new C11711(this.$context, this.$cursor, (Continuation) obj3);
            c11711.L$0 = null;
            c11711.L$1 = (CoroutineScope) obj2;
            c11711.invokeSuspend(Unit.INSTANCE);
            throw null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (this.L$0 != null) {
                throw new ClassCastException();
            }
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PreferenceSearchIndexablesProvider.this.getIndexableTitle((PreferenceScreenMetadata) null, this.$context);
            throw null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.metadata.PreferenceSearchIndexablesProvider$visitPreferenceScreen$1, reason: invalid class name and case insensitive filesystem */
    final class C11721 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function3 $action;
        final /* synthetic */ Context $context;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.settingslib.metadata.PreferenceSearchIndexablesProvider$visitPreferenceScreen$1$1, reason: invalid class name and collision with other inner class name */
        final class C00681 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function3 $action;
            final /* synthetic */ Context $context;
            private /* synthetic */ Object L$0;
            int label;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.settingslib.metadata.PreferenceSearchIndexablesProvider$visitPreferenceScreen$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C00691 extends SuspendLambda implements Function3 {
                final /* synthetic */ CoroutineScope $$this$usePreferenceHierarchyScope;
                final /* synthetic */ Function3 $action;
                final /* synthetic */ Context $context;
                /* synthetic */ Object L$0;
                Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00691(Context context, Function3 function3, CoroutineScope coroutineScope, Continuation continuation) {
                    super(3, continuation);
                    this.$context = context;
                    this.$action = function3;
                    this.$$this$usePreferenceHierarchyScope = coroutineScope;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    if (obj2 != null) {
                        Status$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    C00691 c00691 = new C00691(this.$context, this.$action, this.$$this$usePreferenceHierarchyScope, (Continuation) obj3);
                    c00691.L$0 = null;
                    return c00691.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    if (this.L$0 != null) {
                        Status$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        throw null;
                    }
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    if (this.L$1 == null) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    Status$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00681(Context context, Function3 function3, Continuation continuation) {
                super(2, continuation);
                this.$context = context;
                this.$action = function3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00681 c00681 = new C00681(this.$context, this.$action, continuation);
                c00681.L$0 = obj;
                return c00681;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00681) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FixedArrayMap preferenceScreenMetadataFactories = PreferenceScreenRegistry.INSTANCE.getPreferenceScreenMetadataFactories();
                    C00691 c00691 = new C00691(this.$context, this.$action, coroutineScope, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.label = 1;
                    if (preferenceScreenMetadataFactories.forEachAsync(c00691, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11721(Context context, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$action = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C11721(this.$context, this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11721) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C00681 c00681 = new C00681(this.$context, this.$action, null);
                this.label = 1;
                if (UtilsKt.usePreferenceHierarchyScope(c00681, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final CharSequence getIndexableTitle(PreferenceScreenMetadata preferenceScreenMetadata, Context context) {
        return UtilsKt.getPreferenceScreenTitle(preferenceScreenMetadata, context);
    }

    private final String getKeywords(PreferenceMetadata preferenceMetadata, Context context) {
        AsyncPreferenceMetadata asyncPreferenceMetadata = (AsyncPreferenceMetadata) preferenceMetadata;
        if (asyncPreferenceMetadata.getKeywords() != 0) {
            return context.getString(asyncPreferenceMetadata.getKeywords());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAvailable(PreferenceMetadata preferenceMetadata, Context context) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isDynamic(PreferenceMetadata preferenceMetadata) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isScreenEntryPoint(PreferenceMetadata preferenceMetadata, PreferenceScreenMetadata preferenceScreenMetadata) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] toRawColumnValues(PreferenceMetadata preferenceMetadata, Context context, PreferenceScreenMetadata preferenceScreenMetadata, CharSequence charSequence) {
        Intent launchIntent = preferenceScreenMetadata.getLaunchIntent();
        if (launchIntent == null) {
            return null;
        }
        Object[] objArr = new Object[SearchIndexablesContract.INDEXABLES_RAW_COLUMNS.length];
        objArr[1] = getIndexableTitle(preferenceMetadata, context);
        objArr[5] = getKeywords(preferenceMetadata, context);
        objArr[6] = charSequence;
        int preferenceIcon = UtilsKt.getPreferenceIcon(preferenceMetadata, context);
        if (preferenceIcon != 0) {
            objArr[8] = Integer.valueOf(preferenceIcon);
        }
        objArr[12] = CursorUtil$$ExternalSyntheticOutline0.m(PREFIX, preferenceScreenMetadata.getKey(), "/", ((AsyncPreferenceMetadata) preferenceMetadata).getBindingKey());
        objArr[9] = launchIntent.getAction();
        ComponentName component = launchIntent.getComponent();
        if (component != null) {
            objArr[10] = component.getPackageName();
            objArr[11] = component.getClassName();
        }
        return objArr;
    }

    private final void visitPreferenceScreen(Context context, Function3 function3) {
        BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new C11721(context, function3, null));
    }

    public abstract boolean isCatalystSearchEnabled();

    public MatrixCursor queryDynamicRawData(String[] strArr) {
        MatrixCursor matrixCursor = new MatrixCursor(SearchIndexablesContract.INDEXABLES_RAW_COLUMNS);
        if (!isCatalystSearchEnabled()) {
            return matrixCursor;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Context contextRequireContext = requireContext();
        visitPreferenceScreen(contextRequireContext, new AnonymousClass1(contextRequireContext, matrixCursor, null));
        int count = matrixCursor.getCount();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        StringBuilder sb = new StringBuilder("dynamicRawData: ");
        sb.append(count);
        sb.append(" in ");
        sb.append(jElapsedRealtime2);
        ExifInterface$$ExternalSyntheticOutline1.m(sb, "ms", TAG);
        return matrixCursor;
    }

    public MatrixCursor queryNonIndexableKeys(String[] strArr) {
        return new MatrixCursor(SearchIndexablesContract.NON_INDEXABLES_KEYS_COLUMNS);
    }

    public MatrixCursor queryRawData(String[] strArr) {
        MatrixCursor matrixCursor = new MatrixCursor(SearchIndexablesContract.INDEXABLES_RAW_COLUMNS);
        if (!isCatalystSearchEnabled()) {
            return matrixCursor;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Context contextRequireContext = requireContext();
        visitPreferenceScreen(contextRequireContext, new C11711(contextRequireContext, matrixCursor, null));
        int count = matrixCursor.getCount();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        StringBuilder sb = new StringBuilder("rawData: ");
        sb.append(count);
        sb.append(" in ");
        sb.append(jElapsedRealtime2);
        ExifInterface$$ExternalSyntheticOutline1.m(sb, "ms", TAG);
        return matrixCursor;
    }

    private final CharSequence getIndexableTitle(PreferenceMetadata preferenceMetadata, Context context) {
        return UtilsKt.getPreferenceTitle(preferenceMetadata, context);
    }
}
