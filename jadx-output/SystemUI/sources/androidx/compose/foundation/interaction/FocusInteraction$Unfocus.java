package androidx.compose.foundation.interaction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FocusInteraction$Unfocus implements Interaction {
    private final FocusInteraction$Focus focus;

    public FocusInteraction$Unfocus(FocusInteraction$Focus focusInteraction$Focus) {
        this.focus = focusInteraction$Focus;
    }

    public final FocusInteraction$Focus getFocus() {
        return this.focus;
    }
}
