package constants;

/**
 *
 * @author Nguyen Van
 */
public enum TypeName {

    CODE(1, "test"),
    TEST(2, "Test"),
    DESIGN(3, "design"),
    REVIEW(4, "reviewer");

    private final int id;
    private final String name;

    private TypeName(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    //ham chuyen tu id sang taskName
    public static TypeName fromId(int id) {
        for (TypeName t : TypeName.values()) {
            if (t.id == id) {
                return t;
            }
        }
        throw new IllegalArgumentException("Invalid Task Type ID: " + id);

    }
}
