package keycloak

type Claims struct {
	UserID string `json:"sub,omitempty"`
	Name string `json:"name,omitempty"`
	Email string `json:"email,omitempty"`
	ResourceAccess Client `json:"resource_access,omitempty"`
	JTI            string `json:"jti,omitempty"`
}

type Client struct {
	Gateway Roles `json:"Gateway,omitempty"`
}

type Roles struct {
	Roles []string `json:"roles,omitempty"`
}
