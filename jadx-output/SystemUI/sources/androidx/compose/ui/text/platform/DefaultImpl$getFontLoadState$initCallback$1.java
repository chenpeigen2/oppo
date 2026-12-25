package androidx.compose.ui.text.platform;

import androidx.compose.runtime.MutableState;
import androidx.emoji2.text.EmojiCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultImpl$getFontLoadState$initCallback$1 extends EmojiCompat.InitCallback {
    public /* synthetic */ MutableState $mutableLoaded;
    public /* synthetic */ DefaultImpl this$0;

    @Override // androidx.emoji2.text.EmojiCompat.InitCallback
    public final void onFailed() {
        this.this$0.loadState = EmojiCompatStatus_androidKt.Falsey;
    }

    @Override // androidx.emoji2.text.EmojiCompat.InitCallback
    public final void onInitialized() {
        this.$mutableLoaded.setValue(Boolean.TRUE);
        this.this$0.loadState = new ImmutableBool(true);
    }
}
