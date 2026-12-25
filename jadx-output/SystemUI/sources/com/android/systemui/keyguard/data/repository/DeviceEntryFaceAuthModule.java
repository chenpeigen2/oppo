package com.android.systemui.keyguard.data.repository;

import android.hardware.face.FaceManager;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DeviceEntryFaceAuthModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final TableLogBuffer provideFaceAuthTableLog(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("FaceAuthTableLog", 400);
        }

        public final TableLogBuffer provideFaceDetectTableLog(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("FaceDetectTableLog", 400);
        }

        public final DeviceEntryFaceAuthInteractor providesFaceAuthInteractorInstance(FaceManager faceManager, Lazy lazy, Lazy lazy2) {
            if (faceManager != null) {
                Object obj = lazy.get();
                obj.getClass();
                return (DeviceEntryFaceAuthInteractor) obj;
            }
            Object obj2 = lazy2.get();
            obj2.getClass();
            return (DeviceEntryFaceAuthInteractor) obj2;
        }
    }
}
