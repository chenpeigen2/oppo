package androidx.compose.foundation.interaction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HoverInteraction$Exit implements Interaction {
    private final HoverInteraction$Enter enter;

    public HoverInteraction$Exit(HoverInteraction$Enter hoverInteraction$Enter) {
        this.enter = hoverInteraction$Enter;
    }

    public final HoverInteraction$Enter getEnter() {
        return this.enter;
    }
}
