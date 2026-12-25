package androidx.window.embedding;

import android.content.Context;
import android.content.res.Resources;
import androidx.window.embedding.EmbeddingBackend;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RuleController {
    public static final Companion Companion = new Companion(0);
    private final EmbeddingBackend embeddingBackend;

    public RuleController(EmbeddingBackend embeddingBackend) {
        this.embeddingBackend = embeddingBackend;
    }

    public static final RuleController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public static final Set<EmbeddingRule> parseRules(Context context, int i) {
        return Companion.parseRules(context, i);
    }

    public final void addRule(EmbeddingRule embeddingRule) {
        this.embeddingBackend.addRule(embeddingRule);
    }

    public final Set<EmbeddingRule> getRules() {
        return this.embeddingBackend.getRules();
    }

    public final void removeRule(EmbeddingRule embeddingRule) {
        this.embeddingBackend.removeRule(embeddingRule);
    }

    public final void setRules(Set<? extends EmbeddingRule> set) {
        this.embeddingBackend.setRules(set);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public final RuleController getInstance(Context context) {
            Context applicationContext = context.getApplicationContext();
            EmbeddingBackend.Companion companion = EmbeddingBackend.Companion;
            applicationContext.getClass();
            return new RuleController(companion.getInstance(applicationContext));
        }

        public final Set<EmbeddingRule> parseRules(Context context, int i) throws Resources.NotFoundException {
            Set<EmbeddingRule> rules$window = RuleParser.INSTANCE.parseRules$window(context.getApplicationContext(), i);
            return rules$window == null ? SetsKt__SetsKt.emptySet() : rules$window;
        }

        private Companion() {
        }
    }
}
