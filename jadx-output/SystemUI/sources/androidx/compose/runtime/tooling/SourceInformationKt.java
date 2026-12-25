package androidx.compose.runtime.tooling;

import androidx.compose.runtime.internal.Utils_androidKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SourceInformationKt {
    public static final SourceInformation parseSourceInformation(String str) {
        if (str.length() == 0) {
            return null;
        }
        try {
            return parseSourceInformationInternal(str);
        } catch (ParseException e) {
            Utils_androidKt.logError(e.getMessage(), e);
            return null;
        }
    }

    public static final SourceInformation parseSourceInformationInternal(String str) throws ParseException, NumberFormatException {
        String strTakeUntil;
        boolean z;
        boolean z2;
        Integer numValueOf;
        String strReplaceFirst;
        String strReplaceFirst2;
        SourceInfoParserState sourceInfoParserState = new SourceInfoParserState(str);
        char c = '(';
        int i = 1;
        String strTakeUntilEnd = null;
        if (sourceInfoParserState.matches('C')) {
            sourceInfoParserState.i++;
            if (sourceInfoParserState.matches('C')) {
                sourceInfoParserState.i++;
                z = true;
            } else {
                z = false;
            }
            if (sourceInfoParserState.matches('(')) {
                sourceInfoParserState.i++;
                strTakeUntil = sourceInfoParserState.takeUntil(")");
                sourceInfoParserState.expect();
                sourceInfoParserState.i++;
                z2 = true;
            } else {
                z2 = true;
                strTakeUntil = null;
            }
        } else {
            strTakeUntil = null;
            z = false;
            z2 = false;
        }
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        while (sourceInfoParserState.getI() < sourceInfoParserState.getData().length() - i && Character.isLetter(sourceInfoParserState.getData().charAt(sourceInfoParserState.getI())) && sourceInfoParserState.getData().charAt(sourceInfoParserState.getI() + i) == c) {
            char cCurrent = sourceInfoParserState.current();
            int i2 = i;
            if (cCurrent != 'N') {
                int i3 = sourceInfoParserState.i;
                if (cCurrent != 'P') {
                    sourceInfoParserState.i = i3 + 2;
                    int i4 = 0;
                    while (true) {
                        if (i4 <= 0 && sourceInfoParserState.matches(')')) {
                            sourceInfoParserState.expect();
                            sourceInfoParserState.i++;
                            i = i2;
                            break;
                        }
                        if (sourceInfoParserState.atEnd()) {
                            sourceInfoParserState.throwParseError("unexpected end");
                            Regex$$ExternalSyntheticBUOutline0.m$1();
                            return null;
                        }
                        if (sourceInfoParserState.matches(c)) {
                            i4++;
                        } else if (sourceInfoParserState.matches(')')) {
                            i4--;
                        }
                        sourceInfoParserState.i++;
                    }
                } else {
                    sourceInfoParserState.i = i3 + 2;
                    ArrayList arrayList = new ArrayList();
                    int i5 = 0;
                    for (char c2 = ')'; !sourceInfoParserState.atEnd() && !sourceInfoParserState.matches(c2); c2 = ')') {
                        if (sourceInfoParserState.matches('!')) {
                            sourceInfoParserState.i++;
                            String strTakeUntil2 = sourceInfoParserState.takeUntil("!,)");
                            if (strTakeUntil2.length() != 0) {
                                int i6 = Integer.parseInt(strTakeUntil2);
                                int i7 = 0;
                                while (i6 > 0) {
                                    int size = arrayList.size();
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 >= size) {
                                            arrayList.add(new ParameterSourceInformation(i7, (String) null, 6));
                                            i6--;
                                            break;
                                        }
                                        if (((ParameterSourceInformation) arrayList.get(i8)).getSortedIndex() == i7) {
                                            i7++;
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                            } else {
                                i5 = i2;
                            }
                        } else {
                            int iTakeIntUntil = sourceInfoParserState.takeIntUntil("!:,)");
                            if (sourceInfoParserState.matches(':')) {
                                sourceInfoParserState.i++;
                                strReplaceFirst2 = StringsKt__StringsJVMKt.replaceFirst(sourceInfoParserState.takeUntil("!,)"), "c#", "androidx.compose.", false);
                            } else {
                                strReplaceFirst2 = null;
                            }
                            if (i5 != 0) {
                                int i9 = 0;
                                while (i9 < iTakeIntUntil) {
                                    int size2 = arrayList.size();
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 >= size2) {
                                            arrayList.add(new ParameterSourceInformation(i9, (String) null, 6));
                                            break;
                                        }
                                        if (((ParameterSourceInformation) arrayList.get(i10)).getSortedIndex() == i9) {
                                            i9++;
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                                i5 = 0;
                            }
                            arrayList.add(new ParameterSourceInformation(iTakeIntUntil, strReplaceFirst2, 2));
                        }
                        if (sourceInfoParserState.matches(',')) {
                            sourceInfoParserState.i++;
                        }
                    }
                    sourceInfoParserState.expect();
                    sourceInfoParserState.i++;
                    listEmptyList = arrayList;
                }
            } else {
                sourceInfoParserState.i += 2;
                ArrayList arrayList2 = new ArrayList();
                while (!sourceInfoParserState.atEnd() && !sourceInfoParserState.matches(')')) {
                    String strTakeUntil3 = sourceInfoParserState.takeUntil(":,)");
                    if (sourceInfoParserState.matches(':')) {
                        sourceInfoParserState.i++;
                        strReplaceFirst = StringsKt__StringsJVMKt.replaceFirst(sourceInfoParserState.takeUntil(",)"), "c#", "androidx.compose.", false);
                    } else {
                        strReplaceFirst = null;
                    }
                    arrayList2.add(new ParameterSourceInformation(arrayList2.size(), strTakeUntil3, strReplaceFirst));
                    if (sourceInfoParserState.matches(',')) {
                        sourceInfoParserState.i++;
                    }
                }
                sourceInfoParserState.expect();
                sourceInfoParserState.i++;
                listEmptyList = arrayList2;
            }
            i = i2;
            c = '(';
        }
        List listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        if (sourceInfoParserState.matches(':')) {
            sourceInfoParserState.i++;
        } else {
            listEmptyList2 = new ArrayList();
            while (!sourceInfoParserState.atEnd() && !sourceInfoParserState.matches(':')) {
                if (sourceInfoParserState.matches('*')) {
                    sourceInfoParserState.i++;
                }
                Integer numValueOf2 = !sourceInfoParserState.matches('@') ? Integer.valueOf(sourceInfoParserState.takeIntUntil("@") + 1) : null;
                sourceInfoParserState.i++;
                int iTakeIntUntil2 = sourceInfoParserState.takeIntUntil("L,:");
                if (sourceInfoParserState.matches('L')) {
                    sourceInfoParserState.i++;
                    numValueOf = Integer.valueOf(sourceInfoParserState.takeIntUntil(",:"));
                } else {
                    numValueOf = null;
                }
                int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
                int iIntValue2 = numValueOf != null ? numValueOf.intValue() : -1;
                LocationSourceInformation locationSourceInformation = new LocationSourceInformation();
                locationSourceInformation.lineNumber = iIntValue;
                locationSourceInformation.offset = iTakeIntUntil2;
                locationSourceInformation.length = iIntValue2;
                VarHandle.storeStoreFence();
                listEmptyList2.add(locationSourceInformation);
                if (sourceInfoParserState.matches(',')) {
                    sourceInfoParserState.i++;
                }
            }
            sourceInfoParserState.i++;
        }
        String strTakeUntil4 = sourceInfoParserState.takeUntil("#");
        String str2 = strTakeUntil4.length() > 0 ? strTakeUntil4 : null;
        if (sourceInfoParserState.matches('#')) {
            sourceInfoParserState.i++;
            strTakeUntilEnd = sourceInfoParserState.takeUntilEnd();
        }
        return new SourceInformation(z2, z, strTakeUntil, str2, listEmptyList, strTakeUntilEnd, listEmptyList2, str);
    }
}
