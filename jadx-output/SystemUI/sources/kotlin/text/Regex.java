package kotlin.text;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.mediapanel.util.AodMediaStatisticUtil;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlin.sequences.SequencesKt__SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Regex implements Serializable {
    public static final Companion Companion = new Companion();
    private Set<? extends RegexOption> _options;
    private final Pattern nativePattern;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final String escape(String str) {
            return Pattern.quote(str);
        }

        public final String escapeReplacement(String str) {
            return Matcher.quoteReplacement(str);
        }

        public final Regex fromLiteral(String str) {
            return new Regex(str, RegexOption.LITERAL);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    final class Serialized implements Serializable {
        public static final Companion Companion = new Companion();
        private static final long serialVersionUID = 0;
        private final int flags;
        private final String pattern;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public Serialized(String str, int i) {
            this.pattern = str;
            this.flags = i;
        }

        private final Object readResolve() {
            return new Regex(Pattern.compile(this.pattern, this.flags));
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getPattern() {
            return this.pattern;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.text.Regex$findAll$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, MatchResult.class, AodMediaStatisticUtil.EVENT_NEXT, "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((MatchResult) obj).next();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.text.Regex$splitToSequence$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ CharSequence $input;
        final /* synthetic */ int $limit;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CharSequence charSequence, int i, Continuation continuation) {
            super(2, continuation);
            this.$input = charSequence;
            this.$limit = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = Regex.this.new AnonymousClass1(this.$input, this.$limit, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00ae, code lost:
        
            if (r0.yield(r4, r10) != r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00cc, code lost:
        
            if (r0.yield(r2, r10) == r1) goto L35;
         */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0074 -> B:22:0x0075). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = r10.L$0
                kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r10.label
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L38
                if (r2 == r5) goto L2f
                if (r2 == r4) goto L25
                if (r2 != r3) goto L1e
                java.lang.Object r10 = r10.L$1
                java.util.regex.Matcher r10 = (java.util.regex.Matcher) r10
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lb1
            L1e:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                r10 = 0
                return r10
            L25:
                int r2 = r10.I$1
                java.lang.Object r6 = r10.L$1
                java.util.regex.Matcher r6 = (java.util.regex.Matcher) r6
                kotlin.ResultKt.throwOnFailure(r11)
                goto L75
            L2f:
                java.lang.Object r10 = r10.L$1
                java.util.regex.Matcher r10 = (java.util.regex.Matcher) r10
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lcf
            L38:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlin.text.Regex r11 = kotlin.text.Regex.this
                java.util.regex.Pattern r11 = kotlin.text.Regex.access$getNativePattern$p(r11)
                java.lang.CharSequence r2 = r10.$input
                java.util.regex.Matcher r11 = r11.matcher(r2)
                int r2 = r10.$limit
                if (r2 == r5) goto Lb4
                boolean r2 = r11.find()
                if (r2 != 0) goto L52
                goto Lb4
            L52:
                r2 = 0
                r6 = r11
                r11 = r2
            L55:
                java.lang.CharSequence r7 = r10.$input
                int r8 = r6.start()
                java.lang.CharSequence r7 = r7.subSequence(r2, r8)
                java.lang.String r7 = r7.toString()
                r10.L$0 = r0
                r10.L$1 = r6
                r10.I$0 = r2
                r10.I$1 = r11
                r10.label = r4
                java.lang.Object r2 = r0.yield(r7, r10)
                if (r2 != r1) goto L74
                goto Lce
            L74:
                r2 = r11
            L75:
                int r11 = r6.end()
                int r2 = r2 + r5
                int r7 = r10.$limit
                int r7 = r7 - r5
                if (r2 == r7) goto L8a
                boolean r7 = r6.find()
                if (r7 != 0) goto L86
                goto L8a
            L86:
                r9 = r2
                r2 = r11
                r11 = r9
                goto L55
            L8a:
                java.lang.CharSequence r4 = r10.$input
                int r5 = r4.length()
                java.lang.CharSequence r4 = r4.subSequence(r11, r5)
                java.lang.String r4 = r4.toString()
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r10.L$0 = r5
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r10.L$1 = r5
                r10.I$0 = r11
                r10.I$1 = r2
                r10.label = r3
                java.lang.Object r10 = r0.yield(r4, r10)
                if (r10 != r1) goto Lb1
                goto Lce
            Lb1:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            Lb4:
                java.lang.CharSequence r2 = r10.$input
                java.lang.String r2 = r2.toString()
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r10.L$0 = r3
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r10.L$1 = r11
                r10.label = r5
                java.lang.Object r10 = r0.yield(r2, r10)
                if (r10 != r1) goto Lcf
            Lce:
                return r1
            Lcf:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str, Set<? extends RegexOption> set) {
        Companion companion = Companion;
        Iterator<T> it = set.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= ((FlagEnum) it.next()).getValue();
        }
        companion.getClass();
        this(Pattern.compile(str, (value & 2) != 0 ? value | 64 : value));
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new Serialized(this.nativePattern.pattern(), this.nativePattern.flags());
    }

    public final boolean containsMatchIn(CharSequence charSequence) {
        return this.nativePattern.matcher(charSequence).find();
    }

    public final MatchResult find(CharSequence charSequence, int i) {
        Matcher matcher = this.nativePattern.matcher(charSequence);
        if (matcher.find(i)) {
            return new MatcherMatchResult(matcher, charSequence);
        }
        return null;
    }

    public final Sequence findAll(CharSequence charSequence, int i) {
        if (i < 0 || i > charSequence.length()) {
            Regex$$ExternalSyntheticBUOutline0.m(charSequence.length(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Start index out of bounds: ", ", input length: "));
            return null;
        }
        Regex$$ExternalSyntheticLambda1 regex$$ExternalSyntheticLambda1 = new Regex$$ExternalSyntheticLambda1();
        regex$$ExternalSyntheticLambda1.f$0 = this;
        regex$$ExternalSyntheticLambda1.f$1 = charSequence;
        regex$$ExternalSyntheticLambda1.f$2 = i;
        VarHandle.storeStoreFence();
        return SequencesKt__SequencesKt.generateSequence((Function0) regex$$ExternalSyntheticLambda1, (Function1) AnonymousClass2.INSTANCE);
    }

    public final Set<RegexOption> getOptions() {
        Set set = this._options;
        if (set != null) {
            return set;
        }
        int iFlags = this.nativePattern.flags();
        EnumSet enumSetAllOf = EnumSet.allOf(RegexOption.class);
        enumSetAllOf.getClass();
        Regex$special$$inlined$fromInt$1 regex$special$$inlined$fromInt$1 = new Regex$special$$inlined$fromInt$1();
        regex$special$$inlined$fromInt$1.$value = iFlags;
        VarHandle.storeStoreFence();
        CollectionsKt__MutableCollectionsKt.retainAll(enumSetAllOf, regex$special$$inlined$fromInt$1);
        Set<RegexOption> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        this._options = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    public final String getPattern() {
        return this.nativePattern.pattern();
    }

    public final MatchResult matchAt(CharSequence charSequence, int i) {
        Matcher matcherRegion = this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length());
        if (matcherRegion.lookingAt()) {
            return new MatcherMatchResult(matcherRegion, charSequence);
        }
        return null;
    }

    public final MatchResult matchEntire(CharSequence charSequence) {
        Matcher matcher = this.nativePattern.matcher(charSequence);
        if (matcher.matches()) {
            return new MatcherMatchResult(matcher, charSequence);
        }
        return null;
    }

    public final boolean matches(CharSequence charSequence) {
        return this.nativePattern.matcher(charSequence).matches();
    }

    public final boolean matchesAt(CharSequence charSequence, int i) {
        return this.nativePattern.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length()).lookingAt();
    }

    public final String replace(CharSequence charSequence, Function1 function1) {
        int iIntValue = 0;
        MatchResult matchResultFind = find(charSequence, 0);
        if (matchResultFind == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, iIntValue, matchResultFind.getRange().getStart().intValue());
            sb.append((CharSequence) function1.invoke(matchResultFind));
            iIntValue = matchResultFind.getRange().getEndInclusive().intValue() + 1;
            matchResultFind = matchResultFind.next();
            if (iIntValue >= length) {
                break;
            }
        } while (matchResultFind != null);
        if (iIntValue < length) {
            sb.append(charSequence, iIntValue, length);
        }
        return sb.toString();
    }

    public final String replaceFirst(CharSequence charSequence, String str) {
        return this.nativePattern.matcher(charSequence).replaceFirst(str);
    }

    public final List<String> split(CharSequence charSequence, int i) {
        StringsKt__StringsKt.requireNonNegativeLimit(i);
        Matcher matcher = this.nativePattern.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return CollectionsKt__CollectionsJVMKt.listOf(charSequence.toString());
        }
        int i2 = 10;
        if (i > 0 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i3 >= 0 && arrayList.size() == i3) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public final Sequence splitToSequence(CharSequence charSequence, int i) {
        StringsKt__StringsKt.requireNonNegativeLimit(i);
        return SequencesKt__SequenceBuilderKt.sequence(new AnonymousClass1(charSequence, i, null));
    }

    public final Pattern toPattern() {
        return this.nativePattern;
    }

    public String toString() {
        return this.nativePattern.toString();
    }

    public Regex(String str) {
        this(Pattern.compile(str));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String str, RegexOption regexOption) {
        Companion companion = Companion;
        int value = regexOption.getValue();
        companion.getClass();
        this(Pattern.compile(str, (value & 2) != 0 ? value | 64 : value));
    }

    public Regex(Pattern pattern) {
        this.nativePattern = pattern;
    }

    public final String replace(CharSequence charSequence, String str) {
        return this.nativePattern.matcher(charSequence).replaceAll(str);
    }
}
