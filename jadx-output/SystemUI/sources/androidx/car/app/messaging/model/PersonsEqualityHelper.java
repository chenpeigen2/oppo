package androidx.car.app.messaging.model;

import androidx.core.app.Person;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PersonsEqualityHelper {
    public static final PersonsEqualityHelper INSTANCE = new PersonsEqualityHelper();

    public static final boolean arePersonsEqual(Person person, Person person2) {
        if (person == null && person2 == null) {
            return true;
        }
        if (person == null || person2 == null) {
            return false;
        }
        String key = person.getKey();
        String key2 = person2.getKey();
        return (key == null && key2 == null) ? Intrinsics.areEqual(Objects.toString(person.getName()), Objects.toString(person2.getName())) && Intrinsics.areEqual(person.getUri(), person2.getUri()) && person.mIsBot == person2.mIsBot && person.mIsImportant == person2.mIsImportant : Intrinsics.areEqual(key, key2);
    }

    public static final int getPersonHashCode(Person person) {
        if (person == null) {
            return 0;
        }
        String key = person.getKey();
        return key != null ? key.hashCode() : Objects.hash(person.getName(), person.getUri(), Boolean.valueOf(person.mIsBot), Boolean.valueOf(person.mIsImportant));
    }
}
