package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepRestoreTileConfig {
    private static final String DELIMITER = ",";
    public static final String HIDE_DEVICE_SPACE = "false";
    public static final String SHOW_DEVICE_SPACE = "true";
    public static final String SHOW_SEPARATE_DEVICE_ROOM_KEY = "qs_separate_device_space";
    private static final String TAG = "SepRestoreTileConfig";
    private final ContextInstance contextInstance;
    private final SeparateQsTileListLogBuffer separateQsTileLogger;
    private final SepStaticTileConfigRepository staticTileConfigRepository;
    public static final Companion Companion = new Companion();
    private static final SpanSize LARGE_DEVICE_SPACE_SIZE = SpanCache.INSTANCE.spanSize(4, 1);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SpanSize getLARGE_DEVICE_SPACE_SIZE() {
            return SepRestoreTileConfig.LARGE_DEVICE_SPACE_SIZE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepRestoreTileConfig$checkLocationValidate$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            SepRestoreTileConfig sepRestoreTileConfig = SepRestoreTileConfig.this;
            Companion companion = SepRestoreTileConfig.Companion;
            return sepRestoreTileConfig.checkLocationValidate(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepRestoreTileConfig$loadTilesFromQsSettings$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21491 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C21491(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepRestoreTileConfig.this.loadTilesFromQsSettings(null, null, false, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepRestoreTileConfig$restoreFromDb$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21501 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public C21501(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            SepRestoreTileConfig sepRestoreTileConfig = SepRestoreTileConfig.this;
            Companion companion = SepRestoreTileConfig.Companion;
            return sepRestoreTileConfig.restoreFromDb(null, null, null, null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepRestoreTileConfig$restoreFromQsSettings$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21511 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public C21511(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            SepRestoreTileConfig sepRestoreTileConfig = SepRestoreTileConfig.this;
            Companion companion = SepRestoreTileConfig.Companion;
            return sepRestoreTileConfig.restoreFromQsSettings(null, null, null, null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepRestoreTileConfig$toBZoneTileConfigs$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21521 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C21521(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            SepRestoreTileConfig sepRestoreTileConfig = SepRestoreTileConfig.this;
            Companion companion = SepRestoreTileConfig.Companion;
            return sepRestoreTileConfig.toBZoneTileConfigs(null, this);
        }
    }

    public SepRestoreTileConfig(ContextInstance contextInstance, SepStaticTileConfigRepository sepStaticTileConfigRepository, SeparateQsTileListLogBuffer separateQsTileListLogBuffer) {
        this.contextInstance = contextInstance;
        this.staticTileConfigRepository = sepStaticTileConfigRepository;
        this.separateQsTileLogger = separateQsTileListLogBuffer;
    }

    public final Object buildFinalBZoneTileConfigs(List list, List list2, List list3, List list4, Set set, Set set2, ContinuationImpl continuationImpl) {
        List list5 = list3;
        Set set3 = CollectionsKt___CollectionsKt.toSet(CollectionsKt___CollectionsKt.plus((Collection) list5, (Iterable) list));
        Set set4 = set;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set4) {
            if (!set2.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            String str = (String) obj2;
            if (list4.contains(str) && !set3.contains(str)) {
                arrayList2.add(obj2);
            }
        }
        Set set5 = CollectionsKt___CollectionsKt.toSet(arrayList2);
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.distinct(CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) list2)));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : set4) {
            if (!set2.contains((String) obj3)) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj4 = arrayList3.get(i2);
            i2++;
            String str2 = (String) obj4;
            if (list2.contains(str2) && !set3.contains(str2) && !set5.contains(str2)) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
        int size3 = arrayList4.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj5 = arrayList4.get(i3);
            i3++;
            String str3 = (String) obj5;
            arrayList5.add(TuplesKt.to(str3, Integer.valueOf(list2.indexOf(str3))));
        }
        for (Pair pair : CollectionsKt___CollectionsKt.sortedWith(arrayList5, new SepRestoreTileConfig$reconcileBZoneSpecs$$inlined$sortedBy$1())) {
            String str4 = (String) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            mutableList.remove(str4);
            if (iIntValue > mutableList.size()) {
                mutableList.add(str4);
            } else {
                mutableList.add(iIntValue, str4);
            }
        }
        this.separateQsTileLogger.logTile(TAG, "reconcileBZoneSpecs: restored=" + list + ", current=" + list2 + ", restoredTiles=" + set3 + ", aZoneAutoAdd(excluded)=" + set5 + ", result=" + mutableList);
        List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList);
        List listDistinct = CollectionsKt___CollectionsKt.distinct(CollectionsKt___CollectionsKt.plus((Collection) list5, (Iterable) list4));
        ArrayList arrayList6 = new ArrayList();
        for (Object obj6 : listDistinct) {
            if (!set5.contains((String) obj6)) {
                arrayList6.add(obj6);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        int size4 = arrayList6.size();
        int i4 = 0;
        while (i4 < size4) {
            Object obj7 = arrayList6.get(i4);
            i4++;
            if (!StringsKt__StringsJVMKt.startsWith((String) obj7, "innerFake_", false)) {
                arrayList7.add(obj7);
            }
        }
        int size5 = arrayList7.size();
        int i5 = 0;
        while (i5 < size5) {
            Object obj8 = arrayList7.get(i5);
            i5++;
            String str5 = (String) obj8;
            if (!mutableList2.contains(str5)) {
                mutableList2.add(str5);
            }
        }
        for (String str6 : CollectionsKt___CollectionsKt.reversed(set5)) {
            mutableList2.remove(str6);
            mutableList2.add(0, str6);
        }
        this.separateQsTileLogger.logTile(TAG, "applyAZoneContributionsToBZone: afterBRestore=" + mutableList + ", aZoneAutoAdd=" + set5 + ", mergedA=" + arrayList7 + ", result=" + mutableList2);
        return toBZoneTileConfigs(mutableList2, continuationImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00bd -> B:26:0x00c2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkLocationValidate(com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r19, com.oplus.systemui.plugins.qs.customize.data.model.BackupData r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepRestoreTileConfig.checkLocationValidate(com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity, com.oplus.systemui.plugins.qs.customize.data.model.BackupData, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v22, types: [com.oplusos.systemui.common.model.SpanSize] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0187 -> B:39:0x0196). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadTilesFromQsSettings(java.util.List<java.lang.String> r25, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r26, boolean r27, kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepRestoreTileConfig.loadTilesFromQsSettings(java.util.List, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object reconcileRestore(String str, boolean z, Set<String> set, Set<String> set2, List<String> list, List<String> list2, GridInfoEntity gridInfoEntity, Continuation continuation) {
        if (!z) {
            return restoreFromDb(str, gridInfoEntity, set, set2, list, list2, continuation);
        }
        Object objRestoreFromQsSettings = restoreFromQsSettings(str, gridInfoEntity, set, set2, list, list2, continuation);
        return objRestoreFromQsSettings == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRestoreFromQsSettings : (Pair) objRestoreFromQsSettings;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x06d8  */
    /* JADX WARN: Type inference failed for: r0v64, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v30, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r10v38, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r12v22, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r15v20, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x03c8 -> B:54:0x03df). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x06d8 -> B:100:0x06f5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object restoreFromDb(java.lang.String r24, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r25, java.util.Set r26, java.util.Set r27, java.util.List r28, java.util.List r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instructions count: 2150
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepRestoreTileConfig.restoreFromDb(java.lang.String, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity, java.util.Set, java.util.Set, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01d6 A[LOOP:0: B:38:0x01d0->B:40:0x01d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01fb A[LOOP:1: B:42:0x01f5->B:44:0x01fb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object restoreFromQsSettings(java.lang.String r18, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r19, java.util.Set r20, java.util.Set r21, java.util.List r22, java.util.List r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepRestoreTileConfig.restoreFromQsSettings(java.lang.String, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity, java.util.Set, java.util.Set, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00b2 -> B:21:0x00b6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object toBZoneTileConfigs(java.util.List r17, kotlin.coroutines.jvm.internal.ContinuationImpl r18) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepRestoreTileConfig.toBZoneTileConfigs(java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
