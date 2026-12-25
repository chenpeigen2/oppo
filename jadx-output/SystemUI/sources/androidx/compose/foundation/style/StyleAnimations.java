package androidx.compose.foundation.style;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.ui.unit.Density;
import java.util.Arrays;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StyleAnimations {
    public boolean inGuard;
    private final StyleOuterNode node;
    public int size;
    private final ResolvedStyle currentStyle = new ResolvedStyle();
    private Entry[] values = new Entry[2];

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Entry {
        private AnimationSpec fromSpec;
        private Job job;
        public final int key;
        private Style style;
        private AnimationSpec toSpec;
        private final Animatable anim = AnimatableKt.Animatable(0.0f, 0.01f);
        private final ResolvedStyle styleScope = new ResolvedStyle();
        public int state = 3;

        public Entry(int i, Style style, AnimationSpec animationSpec, AnimationSpec animationSpec2) {
            this.key = i;
            this.style = style;
            this.toSpec = animationSpec;
            this.fromSpec = animationSpec2;
        }

        public final void animateIn(CoroutineScope coroutineScope) {
            Job job = this.job;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.job = BuildersKt.launch$default(coroutineScope, null, null, new StyleAnimations$Entry$animateIn$1(this, null), 3);
        }

        public final void animateOut(CoroutineScope coroutineScope) {
            Job job = this.job;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.job = BuildersKt.launch$default(coroutineScope, null, null, new StyleAnimations$Entry$animateOut$1(this, StyleAnimations.this, null), 3);
        }

        public final Animatable getAnim() {
            return this.anim;
        }

        public final AnimationSpec getFromSpec() {
            return this.fromSpec;
        }

        public final Job getJob() {
            return this.job;
        }

        public final int getKey() {
            return this.key;
        }

        public final int getState() {
            return this.state;
        }

        public final Style getStyle() {
            return this.style;
        }

        public final ResolvedStyle getStyleScope() {
            return this.styleScope;
        }

        public final AnimationSpec getToSpec() {
            return this.toSpec;
        }

        public final void setFromSpec(AnimationSpec animationSpec) {
            this.fromSpec = animationSpec;
        }

        public final void setJob(Job job) {
            this.job = job;
        }

        public final void setState(int i) {
            this.state = i;
        }

        public final void setStyle(Style style) {
            this.style = style;
        }

        public final void setToSpec(AnimationSpec animationSpec) {
            this.toSpec = animationSpec;
        }

        public final void snapIn(CoroutineScope coroutineScope) {
            Job job = this.job;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.job = BuildersKt.launch$default(coroutineScope, null, null, new StyleAnimations$Entry$snapIn$1(this, null), 3);
        }

        public final void snapOut(CoroutineScope coroutineScope) {
            Job job = this.job;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.job = BuildersKt.launch$default(coroutineScope, null, null, new StyleAnimations$Entry$snapOut$1(this, StyleAnimations.this, null), 3);
        }
    }

    public StyleAnimations(StyleOuterNode styleOuterNode) {
        this.node = styleOuterNode;
    }

    public static final void access$cleanupAnimations(StyleAnimations styleAnimations) {
        Entry[] entryArr = styleAnimations.values;
        int i = styleAnimations.size;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Entry entry = entryArr[i3];
            if (entry == null) {
                break;
            }
            if (entry.getState() != 4 || entry.getAnim().isRunning()) {
                if (i2 != i3) {
                    entryArr[i2] = entry;
                    entryArr[i3] = null;
                }
                i2++;
            } else {
                entryArr[i3] = null;
            }
        }
        styleAnimations.size = i2;
        if (i == i2 || styleAnimations.inGuard) {
            return;
        }
        styleAnimations.inGuard = true;
        try {
            styleAnimations.node.resolveStyleAndInvalidate(false);
        } finally {
            styleAnimations.inGuard = false;
        }
    }

    public final void applyAnimationsTo(ResolvedStyle resolvedStyle, Density density, StyleOuterNode styleOuterNode, int i) {
        Entry[] entryArr = this.values;
        int i2 = this.size;
        for (int i3 = 0; i3 < i2; i3++) {
            Entry entry = entryArr[i3];
            if (entry != null) {
                resolvedStyle.copyInto$foundation(entry.getStyleScope());
                entry.getStyleScope().resolve$foundation(entry.getStyle(), styleOuterNode, density, true);
                if ((resolvedStyle.diff$foundation(entry.getStyleScope(), i) & i) != 0) {
                    ResolvedStyleKt.lerp(resolvedStyle, entry.getStyleScope(), ((Number) entry.getAnim().getValue()).floatValue(), i, resolvedStyle);
                }
            }
        }
    }

    public final StyleOuterNode getNode() {
        return this.node;
    }

    public final int postResolve(StyleOuterNode styleOuterNode, Density density, boolean z) {
        Entry[] entryArr = this.values;
        int i = this.size;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Entry entry = entryArr[i3];
            if (entry != null) {
                if (entry.getState() == 3) {
                    entry.getStyleScope().resolve$foundation(entry.getStyle(), styleOuterNode, density, true);
                    i2 |= entry.getStyleScope().flags;
                    if (z) {
                        entry.animateIn(styleOuterNode.getNode().getCoroutineScope());
                    } else {
                        entry.snapIn(styleOuterNode.getNode().getCoroutineScope());
                    }
                } else if (entry.getState() == 1) {
                    entry.setState(4);
                    ResolvedStyle styleScope = entry.getStyleScope();
                    styleScope.getClass();
                    ResolvedStyleKt.EmptyResolvedStyle.copyInto$foundation(styleScope);
                    entry.getStyleScope().resolve$foundation(entry.getStyle(), styleOuterNode, density, true);
                    i2 |= entry.getStyleScope().flags;
                    if (z) {
                        entry.animateOut(styleOuterNode.getNode().getCoroutineScope());
                    } else {
                        entry.snapOut(styleOuterNode.getNode().getCoroutineScope());
                    }
                }
            }
        }
        return i2;
    }

    public final void preResolve() {
        Entry[] entryArr = this.values;
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            Entry entry = entryArr[i2];
            if (entry != null) {
                int state = entry.getState();
                int state2 = 1;
                if (state != 2 && state != 3) {
                    state2 = entry.getState();
                }
                entry.setState(state2);
            }
        }
    }

    public final void record(int i, Style style, AnimationSpec animationSpec, AnimationSpec animationSpec2) {
        Entry entry;
        Entry[] entryArr = this.values;
        int i2 = this.size;
        int i3 = 0;
        while (true) {
            if (i3 < i2) {
                entry = entryArr[i3];
                if (entry != null && entry.getKey() == i) {
                    break;
                } else {
                    i3++;
                }
            } else {
                entry = null;
                break;
            }
        }
        if (entry != null) {
            entry.setStyle(style);
            int state = entry.getState();
            if (state == 1) {
                entry.setState(2);
                return;
            } else {
                if (state != 4) {
                    return;
                }
                entry.setState(3);
                return;
            }
        }
        int i4 = this.size + 1;
        Entry[] entryArr2 = this.values;
        int length = entryArr2.length;
        if (i4 > length) {
            this.values = (Entry[]) Arrays.copyOf(entryArr2, Math.max(length * 2, 2));
        }
        this.values[this.size] = new Entry(i, style, animationSpec, animationSpec2);
        this.size++;
    }

    public final ResolvedStyle withAnimations(Density density, ResolvedStyle resolvedStyle, StyleOuterNode styleOuterNode, int i) {
        ResolvedStyle resolvedStyle2 = this.currentStyle;
        resolvedStyle.copyInto$foundation(resolvedStyle2);
        applyAnimationsTo(resolvedStyle2, density, styleOuterNode, i);
        return resolvedStyle2;
    }
}
