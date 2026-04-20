<script>
    let { data, form } = $props();

    let companies = $derived(data.companies);
    let currentPage = $derived(data.currentPage);
    let nrOfPages = $derived(data.nrOfPages);
    const pageSize = 20;
</script>

<div class="container mt-4">
    <h1>Create Company</h1>

    {#if form?.success}
        <div class="alert alert-success" role="alert">
            Company created successfully!
        </div>
    {/if}

    {#if form?.error}
        <div class="alert alert-danger" role="alert">
            {form.error}
        </div>
    {/if}

    <form method="POST">
        <div class="mb-3">
            <label for="name" class="form-label">Name</label>
            <input id="name" name="name" type="text" class="form-control" required />
        </div>

        <div class="mb-3">
            <label for="email" class="form-label">E-Mail</label>
            <input id="email" name="email" type="email" class="form-control" required />
        </div>

        <button type="submit" class="btn btn-primary" formaction="?/createCompany">Submit</button>
    </form>

    <h1 class="mt-5">All Companies</h1>

    <table class="table">
        <thead>
            <tr>
                <th>Name</th>
                <th>E-Mail</th>
                <th>ID</th>
            </tr>
        </thead>
        <tbody>
            {#each companies as company}
                <tr>
                    <td>{company.name}</td>
                    <td>{company.email}</td>
                    <td>{company.id}</td>
                </tr>
            {/each}
        </tbody>
    </table>

    <nav>
        <ul class="pagination">
            {#each Array(nrOfPages) as _, i}
                <li class="page-item">
                    <a
                        class="page-link"
                        class:active={currentPage == i + 1}
                        href="/companies?pageNumber={i + 1}&pageSize={pageSize}"
                    >{i + 1}</a>
                </li>
            {/each}
        </ul>
    </nav>
</div>

<style>
    .page-link:focus {
        box-shadow: none;
    }
</style>