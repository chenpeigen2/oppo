package androidx.compose.ui.draganddrop;

import android.view.DragEvent;
import android.view.View;
import androidx.collection.ArraySet;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AndroidDragAndDropManager implements View.OnDragListener, DragAndDropManager {
    private final Modifier modifier;
    private final Function3 startDrag;
    private final DragAndDropNode rootDragAndDropNode = new DragAndDropNode(null, 0 == true ? 1 : 0, 3);
    private final ArraySet interestedTargets = new ArraySet(0);

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidDragAndDropManager(Function3 function3) {
        this.startDrag = function3;
        AndroidDragAndDropManager$modifier$1 androidDragAndDropManager$modifier$1 = new AndroidDragAndDropManager$modifier$1();
        androidDragAndDropManager$modifier$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.modifier = androidDragAndDropManager$modifier$1;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropManager
    public Modifier getModifier() {
        return this.modifier;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropManager
    public boolean isInterestedTarget(DragAndDropTarget dragAndDropTarget) {
        return this.interestedTargets.contains(dragAndDropTarget);
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(View view, DragEvent dragEvent) {
        DragAndDropEvent dragAndDropEvent = new DragAndDropEvent(dragEvent);
        switch (dragEvent.getAction()) {
            case 1:
                boolean zAcceptDragAndDropTransfer = this.rootDragAndDropNode.acceptDragAndDropTransfer(dragAndDropEvent);
                Iterator<E> it = this.interestedTargets.iterator();
                while (it.hasNext()) {
                    ((DragAndDropTarget) it.next()).onStarted(dragAndDropEvent);
                }
                break;
            case 2:
                this.rootDragAndDropNode.onMoved(dragAndDropEvent);
                break;
            case 4:
                this.rootDragAndDropNode.onEnded(dragAndDropEvent);
                this.interestedTargets.clear();
                break;
            case 5:
                this.rootDragAndDropNode.onEntered(dragAndDropEvent);
                break;
            case 6:
                this.rootDragAndDropNode.onExited(dragAndDropEvent);
                break;
        }
        return false;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropManager
    public void registerTargetInterest(DragAndDropTarget dragAndDropTarget) {
        this.interestedTargets.add(dragAndDropTarget);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropManager
    /* renamed from: requestDragAndDropTransfer-Uv8p0NA, reason: not valid java name */
    public void mo2722requestDragAndDropTransferUv8p0NA(DragAndDropNode dragAndDropNode, long j) {
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        AndroidDragAndDropManager$requestDragAndDropTransfer$dragAndDropSourceScope$1 androidDragAndDropManager$requestDragAndDropTransfer$dragAndDropSourceScope$1 = new AndroidDragAndDropManager$requestDragAndDropTransfer$dragAndDropSourceScope$1();
        androidDragAndDropManager$requestDragAndDropTransfer$dragAndDropSourceScope$1.$isTransferStarted = ref$BooleanRef;
        androidDragAndDropManager$requestDragAndDropTransfer$dragAndDropSourceScope$1.this$0 = this;
        VarHandle.storeStoreFence();
        dragAndDropNode.m2727startDragAndDropTransferd4ec7I(androidDragAndDropManager$requestDragAndDropTransfer$dragAndDropSourceScope$1, j, new Function0() { // from class: androidx.compose.ui.draganddrop.AndroidDragAndDropManager$requestDragAndDropTransfer$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ref$BooleanRef.element);
            }
        });
    }
}
