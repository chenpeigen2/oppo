package com.oplus.systemui.plugins.qs.customize.data.repo;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.oplus.systemui.aod.utils.NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.customize.data.dao.SepEditTileDaoWrapper;
import com.oplus.systemui.plugins.qs.customize.data.dao.SepGridInfoDao;
import com.oplus.systemui.plugins.qs.customize.data.dao.SepGridInfoDao_Impl;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity;
import com.oplus.systemui.plugins.qs.customize.data.roomdatabase.SepTileRoomDatabase;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepEditDBTileRepository {
    private final ContextInstance contextInstance;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository$deleteTilesBySpec$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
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
            return SepEditDBTileRepository.this.deleteTilesBySpec(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository$deleteTilesByUserID$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21381 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C21381(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepEditDBTileRepository.this.deleteTilesByUserID(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository$insertBatchTilesByTransaction$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21391 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21391(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepEditDBTileRepository.this.insertBatchTilesByTransaction(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository$insertGridInfo$1, reason: invalid class name and case insensitive filesystem */
    final class C21401 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21401(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepEditDBTileRepository.this.insertGridInfo(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository$setTilesByTransaction$1, reason: invalid class name and case insensitive filesystem */
    final class C21411 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21411(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepEditDBTileRepository.this.setTilesByTransaction(0, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository$updateTileInfo$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C21421 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21421(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepEditDBTileRepository.this.updateTileInfo(null, this);
        }
    }

    public SepEditDBTileRepository(ContextInstance contextInstance) {
        this.contextInstance = contextInstance;
    }

    private final SepEditTileDaoWrapper getSepEditTileDao() {
        SepTileRoomDatabase database = SepTileRoomDatabase.Companion.getDatabase(this.contextInstance.getSysUiContext());
        if (database != null) {
            return database.sepEditTileDao();
        }
        return null;
    }

    private final SepGridInfoDao getSepGridInfoDao() {
        SepTileRoomDatabase database = SepTileRoomDatabase.Companion.getDatabase(this.contextInstance.getSysUiContext());
        if (database != null) {
            return database.sepGridInfoDao();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deleteTilesBySpec(java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity> r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository.deleteTilesBySpec(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deleteTilesByUserID(int r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository.deleteTilesByUserID(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object insertBatchTilesByTransaction(java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity> r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository.insertBatchTilesByTransaction(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object insertGridInfo(com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository.insertGridInfo(com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object queryGridInfo(int i, Continuation continuation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                SepGridInfoDao sepGridInfoDao = getSepGridInfoDao();
                GridInfoEntity gridInfoEntityQueryGridInfo = sepGridInfoDao != null ? ((SepGridInfoDao_Impl) sepGridInfoDao).queryGridInfo(i) : null;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis2, "DB Operation Time: ", " ms", "SepTileRoomDatabase-->"));
                }
                return gridInfoEntityQueryGridInfo;
            } catch (SQLiteException e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "SepTileRoomDatabase-->".concat("use: " + e));
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis3, "DB Operation Time: ", " ms", "SepTileRoomDatabase-->"));
                }
                return null;
            }
        } catch (Throwable th) {
            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis4, "DB Operation Time: ", " ms", "SepTileRoomDatabase-->"));
            }
            throw th;
        }
    }

    public final Object queryGridInfos(Continuation continuation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                SepGridInfoDao sepGridInfoDao = getSepGridInfoDao();
                List listQueryGridInfos = sepGridInfoDao != null ? ((SepGridInfoDao_Impl) sepGridInfoDao).queryGridInfos() : null;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis2, "DB Operation Time: ", " ms", "SepTileRoomDatabase-->"));
                }
                return listQueryGridInfos;
            } catch (SQLiteException e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "SepTileRoomDatabase-->".concat("use: " + e));
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis3, "DB Operation Time: ", " ms", "SepTileRoomDatabase-->"));
                }
                return null;
            }
        } catch (Throwable th) {
            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis4, "DB Operation Time: ", " ms", "SepTileRoomDatabase-->"));
            }
            throw th;
        }
    }

    public final Object queryTileInfoByUserId(int i, Continuation continuation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                SepEditTileDaoWrapper sepEditTileDao = getSepEditTileDao();
                List listQueryTileInfoByUserId = sepEditTileDao != null ? sepEditTileDao.queryTileInfoByUserId(i) : null;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis2, "DB Operation Time: ", " ms", "SepTileRoomDatabase-->"));
                }
                return listQueryTileInfoByUserId;
            } catch (SQLiteException e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "SepTileRoomDatabase-->".concat("use: " + e));
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis3, "DB Operation Time: ", " ms", "SepTileRoomDatabase-->"));
                }
                return null;
            }
        } catch (Throwable th) {
            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis4, "DB Operation Time: ", " ms", "SepTileRoomDatabase-->"));
            }
            throw th;
        }
    }

    public final Object queryTileInfoByUserIdAndSpec(int i, String str, Continuation continuation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                SepEditTileDaoWrapper sepEditTileDao = getSepEditTileDao();
                SepTileEntity sepTileEntityQueryTileInfoByUserIdAndSpec = sepEditTileDao != null ? sepEditTileDao.queryTileInfoByUserIdAndSpec(i, str) : null;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis2, "DB Operation Time: ", " ms", "SepTileRoomDatabase-->"));
                }
                return sepTileEntityQueryTileInfoByUserIdAndSpec;
            } catch (SQLiteException e) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "SepTileRoomDatabase-->".concat("use: " + e));
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis3, "DB Operation Time: ", " ms", "SepTileRoomDatabase-->"));
                }
                return null;
            }
        } catch (Throwable th) {
            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis4, "DB Operation Time: ", " ms", "SepTileRoomDatabase-->"));
            }
            throw th;
        }
    }

    public final Object queryTilesByFlow(int i, Continuation continuation) {
        SepEditTileDaoWrapper sepEditTileDao = getSepEditTileDao();
        if (sepEditTileDao != null) {
            return sepEditTileDao.queryTileInfoByFlow(i);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object setTilesByTransaction(int r13, java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity> r14, kotlin.coroutines.Continuation r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository.setTilesByTransaction(int, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateTileInfo(com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepEditDBTileRepository.updateTileInfo(com.oplus.systemui.plugins.qs.customize.data.model.SepTileEntity, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
