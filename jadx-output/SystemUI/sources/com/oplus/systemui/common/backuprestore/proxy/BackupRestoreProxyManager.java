package com.oplus.systemui.common.backuprestore.proxy;

import android.content.Context;
import androidx.collection.ArraySet;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BackupRestoreProxyManager {
    public static final Companion Companion = new Companion();
    private static volatile BackupRestoreProxyManager sInstance;
    private final ArraySet mProxies = new ArraySet(0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final BackupRestoreProxyManager getInstance() {
            if (BackupRestoreProxyManager.sInstance == null) {
                synchronized (BackupRestoreProxyManager.class) {
                    if (BackupRestoreProxyManager.sInstance == null) {
                        BackupRestoreProxyManager.sInstance = new BackupRestoreProxyManager();
                    }
                }
            }
            BackupRestoreProxyManager backupRestoreProxyManager = BackupRestoreProxyManager.sInstance;
            backupRestoreProxyManager.getClass();
            return backupRestoreProxyManager;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.common.backuprestore.proxy.BackupRestoreProxyManager$getAllKeys$1, reason: invalid class name */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ Context $context;
        public /* synthetic */ Object $keys;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    ((ArraySet) this.$keys).addAll(((AbsBackupRestoreProxy) obj).loadKeys(this.$context));
                    break;
                case 1:
                    ((HashMap) this.$keys).putAll(((AbsBackupRestoreProxy) obj).onBackup(this.$context));
                    break;
                default:
                    AbsBackupRestoreProxy absBackupRestoreProxy = (AbsBackupRestoreProxy) obj;
                    HashMap<String, String> map = new HashMap<>();
                    android.util.ArraySet<String> arraySetLoadKeys = absBackupRestoreProxy.loadKeys(this.$context);
                    HashMap map2 = (HashMap) this.$keys;
                    BackupRestoreProxyManager$handleRestore$1$1 backupRestoreProxyManager$handleRestore$1$1 = new BackupRestoreProxyManager$handleRestore$1$1();
                    backupRestoreProxyManager$handleRestore$1$1.$keys = arraySetLoadKeys;
                    backupRestoreProxyManager$handleRestore$1$1.$map = map;
                    VarHandle.storeStoreFence();
                    map2.forEach(backupRestoreProxyManager$handleRestore$1$1);
                    absBackupRestoreProxy.onRestore(this.$context, map);
                    break;
            }
        }
    }

    public final ArraySet getAllKeys(Context context) {
        ArraySet arraySet = new ArraySet(0);
        ArraySet arraySet2 = this.mProxies;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$keys = arraySet;
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        arraySet2.forEach(anonymousClass1);
        return arraySet;
    }

    public final HashMap<String, String> handleBackup(Context context) {
        HashMap<String, String> map = new HashMap<>();
        ArraySet arraySet = this.mProxies;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$keys = map;
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        arraySet.forEach(anonymousClass1);
        return map;
    }

    public final void handleRestore(Context context, HashMap<String, String> map) {
        if (map == null) {
            return;
        }
        ArraySet arraySet = this.mProxies;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.$context = context;
        anonymousClass1.$keys = map;
        VarHandle.storeStoreFence();
        arraySet.forEach(anonymousClass1);
    }

    public final void init(ArraySet arraySet) {
        this.mProxies.addAll(arraySet);
    }
}
