package androidx.compose.ui.input.indirect;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PlatformIndirectPointerEvent extends IndirectPointerEvent {
    @Override // androidx.compose.ui.input.indirect.IndirectPointerEvent
    /* synthetic */ List getChanges();

    @Override // androidx.compose.ui.input.indirect.IndirectPointerEvent
    /* renamed from: getPrimaryDirectionalMotionAxis-nZO2Niw */
    /* synthetic */ int mo3384getPrimaryDirectionalMotionAxisnZO2Niw();

    @Override // androidx.compose.ui.input.indirect.IndirectPointerEvent
    /* renamed from: getType-4ZHQPSE */
    /* synthetic */ int mo3385getType4ZHQPSE();
}
