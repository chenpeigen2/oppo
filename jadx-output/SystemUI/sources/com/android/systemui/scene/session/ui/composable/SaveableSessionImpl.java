package com.android.systemui.scene.session.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.saveable.MapSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import com.android.systemui.scene.session.shared.SessionStorage;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SaveableSessionImpl implements SaveableSession, Session {
    public final /* synthetic */ Session $$delegate_0;
    private final MutableState saveableStorage$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SessionSaver implements Saver {
        public static final SessionSaver INSTANCE;
        public /* synthetic */ Saver $$delegate_0;

        static {
            SessionSaver sessionSaver = new SessionSaver();
            sessionSaver.$$delegate_0 = MapSaverKt.mapSaver(new SaveableSessionImpl$SessionSaver$$ExternalSyntheticLambda0(), new SaveableSessionImpl$SessionSaver$$ExternalSyntheticLambda1(0));
            VarHandle.storeStoreFence();
            INSTANCE = sessionSaver;
        }

        @Override // androidx.compose.runtime.saveable.Saver
        public SaveableSessionImpl restore(Object obj) {
            return (SaveableSessionImpl) this.$$delegate_0.restore(obj);
        }

        @Override // androidx.compose.runtime.saveable.Saver
        public Object save(SaverScope saverScope, SaveableSessionImpl saveableSessionImpl) {
            return this.$$delegate_0.save(saverScope, saveableSessionImpl);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class StorageEntry {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Restored extends StorageEntry {
            private final Object[] inputs;
            private final Saver saver;
            public Object stored;

            public Restored(Object[] objArr, Object obj, Saver saver) {
                this.inputs = objArr;
                this.stored = obj;
                this.saver = saver;
            }

            public final Object[] getInputs() {
                return this.inputs;
            }

            public final Saver getSaver() {
                return this.saver;
            }

            public final Object getStored() {
                return this.stored;
            }

            public final void saveEntry(SaverScope saverScope) {
                Saver saver = this.saver;
                Object obj = this.stored;
                if (obj != null) {
                    saver.save(saverScope, obj);
                }
            }

            public final void setStored(Object obj) {
                this.stored = obj;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Unrestored extends StorageEntry {
            private final Object unrestored;

            public Unrestored(Object obj) {
                this.unrestored = obj;
            }

            public final Object getUnrestored() {
                return this.unrestored;
            }
        }
    }

    public /* synthetic */ SaveableSessionImpl(Map map, int i) {
        this((Map<String, StorageEntry>) ((i & 1) != 0 ? new LinkedHashMap() : map), new SessionStorage());
    }

    public final Map<String, StorageEntry> getSaveableStorage() {
        return (Map) this.saveableStorage$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0183  */
    @Override // com.android.systemui.scene.session.ui.composable.SaveableSession
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T rememberSaveableSession(java.lang.Object[] r8, androidx.compose.runtime.saveable.Saver r9, java.lang.String r10, kotlin.jvm.functions.Function0 r11, androidx.compose.runtime.Composer r12, int r13) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.session.ui.composable.SaveableSessionImpl.rememberSaveableSession(java.lang.Object[], androidx.compose.runtime.saveable.Saver, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):java.lang.Object");
    }

    @Override // com.android.systemui.scene.session.ui.composable.SaveableSession, com.android.systemui.scene.session.ui.composable.Session
    public <T> T rememberSession(String str, Object[] objArr, Function0 function0, Composer composer, int i) {
        composer.startReplaceGroup(357286468);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(357286468, i, -1, "com.android.systemui.scene.session.ui.composable.SaveableSessionImpl.rememberSession (Session.kt:0)");
        }
        T t = (T) this.$$delegate_0.rememberSession(str, objArr, function0, composer, i & Transitions.TRANSIT_END_RECENTS_TRANSITION);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return t;
    }

    public final void setSaveableStorage(Map<String, StorageEntry> map) {
        this.saveableStorage$delegate.setValue(map);
    }

    public SaveableSessionImpl(Map<String, StorageEntry> map, SessionStorage sessionStorage) {
        this.$$delegate_0 = SessionKt.Session(sessionStorage);
        this.saveableStorage$delegate = SnapshotStateKt.mutableStateOf(map, SnapshotStateKt.structuralEqualityPolicy());
    }
}
