package com.android.systemui.scene.session.ui.composable;

import androidx.compose.runtime.saveable.Saver;
import com.android.systemui.scene.session.ui.composable.SaveableSessionImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SaveableSessionImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SaveableSessionImpl f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Object[] f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Saver f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                SaveableSessionImpl saveableSessionImpl = this.f$0;
                saveableSessionImpl.getSaveableStorage().put(this.f$1, new SaveableSessionImpl.StorageEntry.Restored(this.f$2, this.f$3, this.f$4));
                break;
            case 1:
                SaveableSessionImpl saveableSessionImpl2 = this.f$0;
                saveableSessionImpl2.getSaveableStorage().put(this.f$1, new SaveableSessionImpl.StorageEntry.Restored(this.f$2, this.f$3, this.f$4));
                break;
            default:
                SaveableSessionImpl saveableSessionImpl3 = this.f$0;
                saveableSessionImpl3.getSaveableStorage().put(this.f$1, new SaveableSessionImpl.StorageEntry.Restored(this.f$2, this.f$3, this.f$4));
                break;
        }
        return Unit.INSTANCE;
    }
}
