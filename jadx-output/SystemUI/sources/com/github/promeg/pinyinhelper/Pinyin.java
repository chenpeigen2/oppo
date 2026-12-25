package com.github.promeg.pinyinhelper;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.github.promeg.pinyinhelper.Engine;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper$initPinyinDict$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.ahocorasick.interval.IntervalNode;
import org.ahocorasick.interval.Intervalable;
import org.ahocorasick.interval.IntervalableComparatorByPosition;
import org.ahocorasick.interval.IntervalableComparatorBySize;
import org.ahocorasick.trie.Emit;
import org.ahocorasick.trie.State;
import org.ahocorasick.trie.Trie;
import org.ahocorasick.trie.TrieConfig;
import org.ahocorasick.trie.handler.DefaultEmitHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class Pinyin {
    public static List mPinyinDicts;
    public static SegmentationSelector mSelector;
    public static Trie mTrieDict;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Config {
        public List mPinyinDicts;
        public ForwardLongestSelector mSelector;

        public List<FpQLHelper$initPinyinDict$1> getPinyinDicts() {
            return this.mPinyinDicts;
        }

        public SegmentationSelector getSelector() {
            return this.mSelector;
        }
    }

    public static short decodeIndex(byte[] bArr, byte[] bArr2, int i) {
        int i2 = i % 8;
        short s = (short) (bArr2[i] & FastPairConstants.GO_INTENT_NOT_SET);
        return (bArr[i / 8] & PinyinData.BIT_MASKS[i2]) != 0 ? (short) (s | 256) : s;
    }

    public static int getPinyinCode(char c) {
        int i = c - 19968;
        if (i >= 0 && i < 7000) {
            return decodeIndex(PinyinCode1.PINYIN_CODE_PADDING, PinyinCode1.PINYIN_CODE, i);
        }
        if (7000 > i || i >= 14000) {
            return decodeIndex(PinyinCode3.PINYIN_CODE_PADDING, PinyinCode3.PINYIN_CODE, c - 33968);
        }
        return decodeIndex(PinyinCode2.PINYIN_CODE_PADDING, PinyinCode2.PINYIN_CODE, c - 26968);
    }

    public static String toPinyin(String str) {
        ArrayList arrayList;
        boolean z;
        Trie trie = mTrieDict;
        List<FpQLHelper$initPinyinDict$1> list = mPinyinDicts;
        SegmentationSelector segmentationSelector = mSelector;
        Engine.EmitComparator emitComparator = Engine.EMIT_COMPARATOR;
        if (str == null || str.length() == 0) {
            return str;
        }
        if (trie == null || segmentationSelector == null) {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < str.length(); i++) {
                stringBuffer.append(toPinyin(str.charAt(i)));
                if (i != str.length() - 1) {
                    stringBuffer.append("");
                }
            }
            return stringBuffer.toString();
        }
        DefaultEmitHandler defaultEmitHandler = new DefaultEmitHandler();
        defaultEmitHandler.emits = new ArrayList();
        TrieConfig trieConfig = trie.trieConfig;
        State stateNextState = trie.rootState;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            Character chValueOf = Character.valueOf(cCharAt);
            if (trieConfig.caseInsensitive) {
                chValueOf = Character.valueOf(Character.toLowerCase(cCharAt));
            }
            State state = stateNextState;
            stateNextState = stateNextState.nextState(chValueOf, false);
            while (stateNextState == null) {
                state = state.failure;
                stateNextState = state.nextState(chValueOf, false);
            }
            Collection<String> collection = stateNextState.emits;
            if (collection == null) {
                collection = Collections.EMPTY_LIST;
            }
            if (collection == null || collection.isEmpty()) {
                z = false;
            } else {
                z = false;
                for (String str2 : collection) {
                    int length = (i2 - str2.length()) + 1;
                    Emit emit = new Emit();
                    emit.start = length;
                    emit.end = i2;
                    emit.keyword = str2;
                    VarHandle.storeStoreFence();
                    defaultEmitHandler.emits.add(emit);
                    z = true;
                }
            }
            if (z && trieConfig.stopOnHit) {
                break;
            }
        }
        List<Emit> emits = defaultEmitHandler.getEmits();
        if (trieConfig.onlyWholeWords) {
            ArrayList arrayList2 = new ArrayList();
            for (Emit emit2 : emits) {
                if ((emit2.getStart() != 0 && Character.isAlphabetic(str.charAt(emit2.getStart() - 1))) || (emit2.getEnd() + 1 != str.length() && Character.isAlphabetic(str.charAt(emit2.getEnd() + 1)))) {
                    arrayList2.add(emit2);
                }
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                emits.remove((Emit) obj);
            }
        }
        if (trieConfig.onlyWholeWordsWhiteSpaceSeparated) {
            long length2 = str.length();
            ArrayList arrayList3 = new ArrayList();
            for (Emit emit3 : emits) {
                if ((emit3.getStart() != 0 && !Character.isWhitespace(str.charAt(emit3.getStart() - 1))) || (emit3.getEnd() + 1 != length2 && !Character.isWhitespace(str.charAt(emit3.getEnd() + 1)))) {
                    arrayList3.add(emit3);
                }
            }
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                emits.remove((Emit) obj2);
            }
        }
        if (!trieConfig.allowOverlaps) {
            IntervalNode intervalNode = new IntervalNode(emits);
            Collections.sort(emits, new IntervalableComparatorBySize());
            TreeSet treeSet = new TreeSet();
            for (Emit emit4 : emits) {
                if (!treeSet.contains(emit4)) {
                    treeSet.addAll(intervalNode.findOverlaps(emit4));
                }
            }
            Iterator it = treeSet.iterator();
            while (it.hasNext()) {
                emits.remove((Intervalable) it.next());
            }
            Collections.sort(emits, new IntervalableComparatorByPosition());
        }
        if (emits == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(emits);
            Collections.sort(arrayList, ForwardLongestSelector.HIT_COMPARATOR);
            TreeSet treeSet2 = new TreeSet();
            int size3 = arrayList.size();
            int end = -1;
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList.get(i5);
                i5++;
                Emit emit5 = (Emit) obj3;
                if (emit5.getStart() <= end || emit5.getEnd() <= end) {
                    treeSet2.add(emit5);
                } else {
                    end = emit5.getEnd();
                }
            }
            arrayList.removeAll(treeSet2);
        }
        Collections.sort(arrayList, Engine.EMIT_COMPARATOR);
        StringBuffer stringBuffer2 = new StringBuffer();
        int i6 = 0;
        int i7 = 0;
        while (i6 < str.length()) {
            if (i7 < arrayList.size() && i6 == ((Emit) arrayList.get(i7)).getStart()) {
                String keyword = ((Emit) arrayList.get(i7)).getKeyword();
                if (list != null) {
                    for (FpQLHelper$initPinyinDict$1 fpQLHelper$initPinyinDict$1 : list) {
                        if (fpQLHelper$initPinyinDict$1 != null) {
                            fpQLHelper$initPinyinDict$1.mapping();
                            if (fpQLHelper$initPinyinDict$1.mapping().keySet() != null) {
                                fpQLHelper$initPinyinDict$1.mapping();
                                if (fpQLHelper$initPinyinDict$1.mapping().keySet().contains(keyword)) {
                                    fpQLHelper$initPinyinDict$1.mapping();
                                    String[] strArr = (String[]) fpQLHelper$initPinyinDict$1.mapping().get(keyword);
                                    for (int i8 = 0; i8 < strArr.length; i8++) {
                                        stringBuffer2.append(strArr[i8].toUpperCase());
                                        if (i8 != strArr.length - 1) {
                                            stringBuffer2.append("");
                                        }
                                    }
                                    int size4 = ((Emit) arrayList.get(i7)).size() + i6;
                                    i7++;
                                    i6 = size4;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("No pinyin dict contains word: ", keyword));
                return null;
            }
            stringBuffer2.append(toPinyin(str.charAt(i6)));
            i6++;
            if (i6 != str.length()) {
                stringBuffer2.append("");
            }
        }
        return stringBuffer2.toString();
    }

    public static String toPinyin(char c) {
        if ((19968 > c || c > 40869 || getPinyinCode(c) <= 0) && 12295 != c) {
            return String.valueOf(c);
        }
        if (c == 12295) {
            return "LING";
        }
        return PinyinData.PINYIN_TABLE[getPinyinCode(c)];
    }
}
