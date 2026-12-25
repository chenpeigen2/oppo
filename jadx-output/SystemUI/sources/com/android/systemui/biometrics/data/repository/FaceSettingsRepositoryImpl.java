package com.android.systemui.biometrics.data.repository;

import android.os.Handler;
import com.android.systemui.biometrics.data.repository.FaceUserSettingsRepositoryImpl;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FaceSettingsRepositoryImpl implements FaceSettingsRepository {
    private final Handler mainHandler;
    private final SecureSettings secureSettings;
    private final ConcurrentHashMap<Integer, FaceUserSettingsRepository> userSettings = new ConcurrentHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.data.repository.FaceSettingsRepositoryImpl$forUser$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function {
        public /* synthetic */ Integer $id;
        public /* synthetic */ FaceSettingsRepositoryImpl this$0;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            FaceUserSettingsRepositoryImpl faceUserSettingsRepositoryImpl = new FaceUserSettingsRepositoryImpl(this.$id.intValue(), this.this$0.mainHandler, this.this$0.secureSettings);
            faceUserSettingsRepositoryImpl.start();
            return faceUserSettingsRepositoryImpl;
        }
    }

    public FaceSettingsRepositoryImpl(Handler handler, SecureSettings secureSettings) {
        this.mainHandler = handler;
        this.secureSettings = secureSettings;
    }

    @Override // com.android.systemui.biometrics.data.repository.FaceSettingsRepository
    public FaceUserSettingsRepository forUser(Integer num) {
        if (num == null) {
            return FaceUserSettingsRepositoryImpl.Empty.INSTANCE;
        }
        ConcurrentHashMap<Integer, FaceUserSettingsRepository> concurrentHashMap = this.userSettings;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$id = num;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        FaceUserSettingsRepository faceUserSettingsRepositoryComputeIfAbsent = concurrentHashMap.computeIfAbsent(num, anonymousClass1);
        faceUserSettingsRepositoryComputeIfAbsent.getClass();
        return faceUserSettingsRepositoryComputeIfAbsent;
    }
}
