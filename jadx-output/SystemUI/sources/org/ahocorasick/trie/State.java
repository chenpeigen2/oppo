package org.ahocorasick.trie;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class State {
    public final int depth;
    public final State rootState;
    public final Map success = new HashMap();
    public State failure = null;
    public Set emits = null;

    public State(int i) {
        this.depth = i;
        this.rootState = i == 0 ? this : null;
    }

    public int getDepth() {
        return this.depth;
    }

    public Collection<State> getStates() {
        return this.success.values();
    }

    public Collection<Character> getTransitions() {
        return this.success.keySet();
    }

    public final State nextState(Character ch, boolean z) {
        State state;
        State state2 = (State) this.success.get(ch);
        return (z || state2 != null || (state = this.rootState) == null) ? state2 : state;
    }

    public void setFailure(State state) {
        this.failure = state;
    }
}
