package query

const (
	// Accounts
	GetAccountByID = `
		SELECT 
			id,
			alias,
			cvu,
			available_amount,
			user_id,
			status
		FROM accounts
			WHERE id = ?
	`
	GetAccountByUser = `
	SELECT 
	id,
	alias,
	cvu,
	available_amount,
	user_id,
	status
	FROM accounts
	WHERE user_id = ?
	`
	GetAccountByIDAndUserID = `
	SELECT 
	id,
	alias,
	cvu,
	available_amount,
	user_id,
	status
	FROM accounts
	WHERE user_id = ?
	AND id = ?
	`
	GetAccountByCVUAndUserID = `
	SELECT 
	id,
	alias,
	cvu,
	available_amount,
	user_id,
	status
	FROM accounts
	WHERE user_id = ?
	AND cvu = ?
	`
	CreateAccount = `
		INSERT INTO accounts(
			alias,
			cvu,
			available_amount,
			user_id,
			status
		) VALUES (?, ?, ?, ?, ?)
	`
	UpdateAlias = `
		UPDATE accounts
			SET alias = ?
		WHERE user_id = ? 
			AND id = ?
	`
	UpdateAmount = `
	UPDATE accounts
		SET available_amount = ?
	WHERE user_id = ? 
		AND cvu = ?
	`
	UpdateStatus = `
	UPDATE accounts
		SET status = ?
	WHERE user_id = ?
	`
	ExistsAlias = `
		SELECT alias
		FROM accounts
			WHERE alias = ?
	`
	ExistsCVU = `
		SELECT cvu
		FROM accounts
			WHERE cvu = ?
	`

	CountAlias = `
		SELECT COUNT(*)
		FROM random_words
	`
	GetRandomAlias = `
		SELECT word
		FROM random_words
			WHERE id = ?
	`
)
