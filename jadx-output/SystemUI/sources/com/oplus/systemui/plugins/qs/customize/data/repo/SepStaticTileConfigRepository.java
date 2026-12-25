package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig;
import com.oplusos.systemui.common.model.SpanCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepStaticTileConfigRepository implements ISepStaticTileConfigRepository {
    private static final String CONFIG_FILENAME = "septiles_contain_allsystem_config.json";
    public static final Companion Companion = new Companion();
    private static final String KEY_DEFAULT_SIZE = "defaultSize";
    private static final String KEY_SPEC = "spec";
    private static final String KEY_SUPPORT_SIZES = "supportSizes";
    private static final String TAG = "SepStaticTileConfigRepository";
    private final CoroutineDispatcher bgDispatcher;
    private final ContextInstance contextInstance;
    private final Mutex mutex = MutexKt.Mutex(false);
    public Map tileConfigs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$getTileConfig$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepStaticTileConfigRepository.this.getTileConfig(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$getTileConfigs$1, reason: invalid class name and case insensitive filesystem */
    final class C21531 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C21531(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepStaticTileConfigRepository.this.getTileConfigs(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$loadAndCachedTilesIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    final class C21541 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21541(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepStaticTileConfigRepository.this.loadAndCachedTilesIfNeeded(this);
        }
    }

    public SepStaticTileConfigRepository(ContextInstance contextInstance, CoroutineDispatcher coroutineDispatcher) {
        this.contextInstance = contextInstance;
        this.bgDispatcher = coroutineDispatcher;
    }

    public static final List access$getSupportSizesFromJson(SepStaticTileConfigRepository sepStaticTileConfigRepository, JSONObject jSONObject) throws JSONException {
        sepStaticTileConfigRepository.getClass();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(KEY_SUPPORT_SIZES);
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            arrayList.addAll(TileStaticConfig.Companion.getDEFAULT_SUPPORT_SIZES());
            return arrayList;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONArray jSONArray = jSONArrayOptJSONArray.getJSONArray(i);
            arrayList.add(SpanCache.INSTANCE.spanSize(jSONArray.getInt(0), jSONArray.getInt(1)));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepStaticTileConfigRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getTileConfig(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$getTileConfig$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$getTileConfig$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$getTileConfig$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L42
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r5.loadAndCachedTilesIfNeeded(r0)
            if (r7 != r1) goto L42
            return r1
        L42:
            java.util.Map r5 = r5.tileConfigs
            if (r5 != 0) goto L47
            goto L48
        L47:
            r3 = r5
        L48:
            java.lang.Object r5 = r3.get(r6)
            com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig r5 = (com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig) r5
            if (r5 != 0) goto L56
            com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig$Companion r5 = com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig.Companion
            com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig r5 = r5.createDefault(r6)
        L56:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository.getTileConfig(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepStaticTileConfigRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getTileConfigs(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository.C21531
            if (r0 == 0) goto L13
            r0 = r6
            com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$getTileConfigs$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository.C21531) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$getTileConfigs$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$getTileConfigs$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3c
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            java.lang.Object r6 = r5.loadAndCachedTilesIfNeeded(r0)
            if (r6 != r1) goto L3c
            return r1
        L3c:
            java.util.Map r5 = r5.tileConfigs
            if (r5 != 0) goto L41
            return r3
        L41:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository.getTileConfigs(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadAndCachedTilesIfNeeded(kotlin.coroutines.jvm.internal.ContinuationImpl r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository.C21541
            if (r0 == 0) goto L13
            r0 = r9
            com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$loadAndCachedTilesIfNeeded$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository.C21541) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$loadAndCachedTilesIfNeeded$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$loadAndCachedTilesIfNeeded$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L38
            java.lang.Object r8 = r0.L$1
            com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository r8 = (com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository) r8
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L36
            goto L7f
        L36:
            r8 = move-exception
            goto L8d
        L38:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r6
        L3e:
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r5
            goto L60
        L49:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.Map r9 = r8.tileConfigs
            if (r9 != 0) goto L91
            kotlinx.coroutines.sync.Mutex r9 = r8.mutex
            r0.L$0 = r9
            r0.I$0 = r3
            r0.label = r5
            java.lang.Object r2 = r9.lock(r6, r0)
            if (r2 != r1) goto L5f
            goto L7b
        L5f:
            r2 = r3
        L60:
            java.util.Map r5 = r8.tileConfigs     // Catch: java.lang.Throwable -> L87
            if (r5 != 0) goto L89
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L87
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L87
            r0.I$0 = r2     // Catch: java.lang.Throwable -> L87
            r0.I$1 = r3     // Catch: java.lang.Throwable -> L87
            r0.label = r4     // Catch: java.lang.Throwable -> L87
            kotlinx.coroutines.CoroutineDispatcher r2 = r8.bgDispatcher     // Catch: java.lang.Throwable -> L87
            com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$loadTilesLocked$2 r3 = new com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository$loadTilesLocked$2     // Catch: java.lang.Throwable -> L87
            r3.<init>(r8, r6)     // Catch: java.lang.Throwable -> L87
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r3, r0)     // Catch: java.lang.Throwable -> L87
            if (r0 != r1) goto L7c
        L7b:
            return r1
        L7c:
            r7 = r0
            r0 = r9
            r9 = r7
        L7f:
            java.util.Map r9 = (java.util.Map) r9     // Catch: java.lang.Throwable -> L36
            r8.tileConfigs = r9     // Catch: java.lang.Throwable -> L36
            r9 = r0
            goto L89
        L85:
            r0 = r9
            goto L8d
        L87:
            r8 = move-exception
            goto L85
        L89:
            r9.unlock(r6)
            goto L91
        L8d:
            r0.unlock(r6)
            throw r8
        L91:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository.loadAndCachedTilesIfNeeded(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
