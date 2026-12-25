package com.google.common.base;

import com.google.common.base.CharMatcher;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class Splitter {
    public AnonymousClass1 strategy;
    public CharMatcher trimmer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.common.base.Splitter$1, reason: invalid class name */
    public final class AnonymousClass1 {
        public /* synthetic */ CharMatcher.Is val$separatorMatcher;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.google.common.base.Splitter$1$1, reason: invalid class name and collision with other inner class name */
        public final class C06491 implements Iterator {
            public int limit;
            public Object next;
            public int offset;
            public AbstractIterator$State state;
            public /* synthetic */ AnonymousClass1 this$0;
            public CharSequence toSplit;
            public CharMatcher trimmer;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                AbstractIterator$State abstractIterator$State;
                String string;
                AbstractIterator$State abstractIterator$State2 = this.state;
                AbstractIterator$State abstractIterator$State3 = AbstractIterator$State.FAILED;
                Preconditions.checkState(abstractIterator$State2 != abstractIterator$State3);
                int iOrdinal = this.state.ordinal();
                if (iOrdinal == 0) {
                    return true;
                }
                if (iOrdinal != 2) {
                    this.state = abstractIterator$State3;
                    int i = this.offset;
                    while (true) {
                        int length = this.offset;
                        abstractIterator$State = AbstractIterator$State.DONE;
                        if (length == -1) {
                            this.state = abstractIterator$State;
                            string = null;
                            break;
                        }
                        CharMatcher.Is is = this.this$0.val$separatorMatcher;
                        String str = (String) this.toSplit;
                        int length2 = str.length();
                        Preconditions.checkPositionIndex(length, length2);
                        while (true) {
                            if (length >= length2) {
                                length = -1;
                                break;
                            }
                            if (is.matches(str.charAt(length))) {
                                break;
                            }
                            length++;
                        }
                        if (length == -1) {
                            length = ((String) this.toSplit).length();
                            this.offset = -1;
                        } else {
                            this.offset = length + 1;
                        }
                        int i2 = this.offset;
                        if (i2 == i) {
                            int i3 = i2 + 1;
                            this.offset = i3;
                            if (i3 > ((String) this.toSplit).length()) {
                                this.offset = -1;
                            }
                        } else {
                            while (i < length && this.trimmer.matches(((String) this.toSplit).charAt(i))) {
                                i++;
                            }
                            while (length > i) {
                                if (!this.trimmer.matches(((String) this.toSplit).charAt(length - 1))) {
                                    break;
                                }
                                length--;
                            }
                            int i4 = this.limit;
                            if (i4 == 1) {
                                length = ((String) this.toSplit).length();
                                this.offset = -1;
                                while (length > i) {
                                    if (!this.trimmer.matches(((String) this.toSplit).charAt(length - 1))) {
                                        break;
                                    }
                                    length--;
                                }
                            } else {
                                this.limit = i4 - 1;
                            }
                            string = ((String) this.toSplit).subSequence(i, length).toString();
                        }
                    }
                    this.next = string;
                    if (this.state != abstractIterator$State) {
                        this.state = AbstractIterator$State.READY;
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.Iterator
            public final Object next() {
                if (!hasNext()) {
                    Regex$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                this.state = AbstractIterator$State.NOT_READY;
                Object obj = this.next;
                this.next = null;
                return obj;
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.common.base.Splitter$5, reason: invalid class name */
    public final class AnonymousClass5 implements Iterable {
        public /* synthetic */ Splitter this$0;
        public /* synthetic */ CharSequence val$sequence;

        @Override // java.lang.Iterable
        public final Iterator iterator() {
            Splitter splitter = this.this$0;
            CharSequence charSequence = this.val$sequence;
            AnonymousClass1 anonymousClass1 = splitter.strategy;
            AnonymousClass1.C06491 c06491 = new AnonymousClass1.C06491();
            c06491.this$0 = anonymousClass1;
            c06491.state = AbstractIterator$State.NOT_READY;
            c06491.offset = 0;
            c06491.trimmer = splitter.trimmer;
            c06491.limit = Integer.MAX_VALUE;
            c06491.toSplit = charSequence;
            VarHandle.storeStoreFence();
            return c06491;
        }

        public final String toString() {
            Joiner joiner = new Joiner();
            joiner.separator = ", ";
            VarHandle.storeStoreFence();
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            joiner.appendTo(sb, iterator());
            sb.append(']');
            return sb.toString();
        }
    }
}
