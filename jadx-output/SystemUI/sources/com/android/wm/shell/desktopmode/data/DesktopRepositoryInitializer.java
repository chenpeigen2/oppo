package com.android.wm.shell.desktopmode.data;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DesktopRepositoryInitializer {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DeskRootHelper {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class DeskRootRemovalRequest {
            private final int deskId;
            private final int userId;

            public DeskRootRemovalRequest(int i, int i2) {
                this.deskId = i;
                this.userId = i2;
            }

            public static /* synthetic */ DeskRootRemovalRequest copy$default(DeskRootRemovalRequest deskRootRemovalRequest, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = deskRootRemovalRequest.deskId;
                }
                if ((i3 & 2) != 0) {
                    i2 = deskRootRemovalRequest.userId;
                }
                return deskRootRemovalRequest.copy(i, i2);
            }

            public final int component1() {
                return this.deskId;
            }

            public final int component2() {
                return this.userId;
            }

            public final DeskRootRemovalRequest copy(int i, int i2) {
                return new DeskRootRemovalRequest(i, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof DeskRootRemovalRequest)) {
                    return false;
                }
                DeskRootRemovalRequest deskRootRemovalRequest = (DeskRootRemovalRequest) obj;
                return this.deskId == deskRootRemovalRequest.deskId && this.userId == deskRootRemovalRequest.userId;
            }

            public final int getDeskId() {
                return this.deskId;
            }

            public final int getUserId() {
                return this.userId;
            }

            public int hashCode() {
                return Integer.hashCode(this.userId) + (Integer.hashCode(this.deskId) * 31);
            }

            public String toString() {
                return MutableVectorKt$$ExternalSyntheticOutline0.m("DeskRootRemovalRequest(deskId=", this.deskId, this.userId, ", userId=", ")");
            }
        }

        Object recreateDeskRoot(int i, int i2, int i3, Continuation continuation);

        Object removeDeskRoots(List<DeskRootRemovalRequest> list, Continuation continuation);
    }

    DeskRootHelper getDeskRootHelper();

    void initialize(DesktopUserRepositories desktopUserRepositories);

    StateFlow isInitialized();

    void setDeskRootHelper(DeskRootHelper deskRootHelper);
}
