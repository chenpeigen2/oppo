package com.android.systemui.notetask;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoteTaskInitializer$handleKeyGestureEvent$2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NoteTaskInitializer this$0;

    public /* synthetic */ NoteTaskInitializer$handleKeyGestureEvent$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.controller.showNoteTask(NoteTaskEntryPoint.TAIL_BUTTON);
                break;
            default:
                this.this$0.controller.showNoteTask(NoteTaskEntryPoint.KEYBOARD_SHORTCUT);
                break;
        }
    }
}
