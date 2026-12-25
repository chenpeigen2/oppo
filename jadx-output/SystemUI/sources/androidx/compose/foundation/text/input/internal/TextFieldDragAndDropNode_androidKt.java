package androidx.compose.foundation.text.input.internal;

import android.view.DragEvent;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import androidx.compose.ui.draganddrop.DragAndDropTargetModifierNode;
import androidx.compose.ui.draganddrop.DragAndDrop_androidKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.AndroidClipboardManager_androidKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldDragAndDropNode_androidKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.input.internal.TextFieldDragAndDropNode_androidKt$textFieldDragAndDropNode$2, reason: invalid class name */
    public final class AnonymousClass2 implements DragAndDropTarget {
        public /* synthetic */ Function1 $dragAndDropRequestPermission;
        public /* synthetic */ Function1 $onChanged;
        public /* synthetic */ Function2 $onDrop;
        public /* synthetic */ Function1 $onEnded;
        public /* synthetic */ Function1 $onEntered;
        public /* synthetic */ Function1 $onExited;
        public /* synthetic */ Function1 $onMoved;
        public /* synthetic */ Function1 $onStarted;

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public final void onChanged(DragAndDropEvent dragAndDropEvent) {
            Function1 function1 = this.$onChanged;
            if (function1 != null) {
                function1.invoke(dragAndDropEvent);
            }
        }

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public final boolean onDrop(DragAndDropEvent dragAndDropEvent) {
            this.$dragAndDropRequestPermission.invoke(dragAndDropEvent);
            return ((Boolean) this.$onDrop.invoke(AndroidClipboardManager_androidKt.toClipEntry(DragAndDrop_androidKt.toAndroidDragEvent(dragAndDropEvent).getClipData()), AndroidClipboardManager_androidKt.toClipMetadata(DragAndDrop_androidKt.toAndroidDragEvent(dragAndDropEvent).getClipDescription()))).booleanValue();
        }

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public final void onEnded(DragAndDropEvent dragAndDropEvent) {
            Function1 function1 = this.$onEnded;
            if (function1 != null) {
                function1.invoke(dragAndDropEvent);
            }
        }

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public final void onEntered(DragAndDropEvent dragAndDropEvent) {
            Function1 function1 = this.$onEntered;
            if (function1 != null) {
                function1.invoke(dragAndDropEvent);
            }
        }

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public final void onExited(DragAndDropEvent dragAndDropEvent) {
            Function1 function1 = this.$onExited;
            if (function1 != null) {
                function1.invoke(dragAndDropEvent);
            }
        }

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public final void onMoved(DragAndDropEvent dragAndDropEvent) {
            DragEvent androidDragEvent = DragAndDrop_androidKt.toAndroidDragEvent(dragAndDropEvent);
            Function1 function1 = this.$onMoved;
            if (function1 != null) {
                float x = androidDragEvent.getX();
                float y = androidDragEvent.getY();
                function1.invoke(Offset.m2828boximpl((Float.floatToRawIntBits(x) << 32) | (Float.floatToRawIntBits(y) & 4294967295L)));
            }
        }

        @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
        public final void onStarted(DragAndDropEvent dragAndDropEvent) {
            Function1 function1 = this.$onStarted;
            if (function1 != null) {
                function1.invoke(dragAndDropEvent);
            }
        }
    }

    public static final DragAndDropTargetModifierNode textFieldDragAndDropNode(Function0 function0, Function2 function2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17) {
        TextFieldDragAndDropNode_androidKt$$ExternalSyntheticLambda0 textFieldDragAndDropNode_androidKt$$ExternalSyntheticLambda0 = new TextFieldDragAndDropNode_androidKt$$ExternalSyntheticLambda0();
        textFieldDragAndDropNode_androidKt$$ExternalSyntheticLambda0.f$0 = function0;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$dragAndDropRequestPermission = function1;
        anonymousClass2.$onDrop = function2;
        anonymousClass2.$onStarted = function12;
        anonymousClass2.$onEntered = function13;
        anonymousClass2.$onMoved = function14;
        anonymousClass2.$onExited = function16;
        anonymousClass2.$onChanged = function15;
        anonymousClass2.$onEnded = function17;
        VarHandle.storeStoreFence();
        return DragAndDropNodeKt.DragAndDropTargetModifierNode(textFieldDragAndDropNode_androidKt$$ExternalSyntheticLambda0, anonymousClass2);
    }
}
