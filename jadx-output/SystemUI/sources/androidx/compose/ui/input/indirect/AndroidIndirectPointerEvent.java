package androidx.compose.ui.input.indirect;

import android.view.MotionEvent;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidIndirectPointerEvent implements PlatformIndirectPointerEvent {
    private final List<IndirectPointerInputChange> changes;
    private final MotionEvent nativeEvent;
    public final int primaryDirectionalMotionAxis;
    public final int type;

    public AndroidIndirectPointerEvent(List list, int i, int i2, MotionEvent motionEvent) {
        this.changes = list;
        this.type = i;
        this.primaryDirectionalMotionAxis = i2;
        this.nativeEvent = motionEvent;
        if (getChanges().isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m("changes cannot be empty");
            throw null;
        }
    }

    @Override // androidx.compose.ui.input.indirect.PlatformIndirectPointerEvent, androidx.compose.ui.input.indirect.IndirectPointerEvent
    public List<IndirectPointerInputChange> getChanges() {
        return this.changes;
    }

    public final MotionEvent getNativeEvent$ui() {
        return this.nativeEvent;
    }

    @Override // androidx.compose.ui.input.indirect.PlatformIndirectPointerEvent, androidx.compose.ui.input.indirect.IndirectPointerEvent
    /* renamed from: getPrimaryDirectionalMotionAxis-nZO2Niw, reason: not valid java name */
    public int mo3384getPrimaryDirectionalMotionAxisnZO2Niw() {
        return this.primaryDirectionalMotionAxis;
    }

    @Override // androidx.compose.ui.input.indirect.PlatformIndirectPointerEvent, androidx.compose.ui.input.indirect.IndirectPointerEvent
    /* renamed from: getType-4ZHQPSE, reason: not valid java name */
    public int mo3385getType4ZHQPSE() {
        return this.type;
    }
}
