function redirectToFieldPage(messageId) {
    window.location.href = `/field?messageId=${messageId}`;
}

function kindFormatter(key) {
    switch (key) {
        case 'header':
            return `<span class="badge bg-primary">${key}</span>`;
        case 'payload':
            return `<span class="badge bg-success">${key}</span>`
        case 'request':
            return `<span class="badge bg-secondary">${key}</span>`
        case 'response':
            return `<span class="badge bg-info">${key}</span>`
        default:
            return `<span class="badge bg-white text-dark border">${key}</span>`;
    }
}

function initKindSelect() {
    $(".alk-select-kind").each(function () {
        let tomSelect = new TomSelect(this, {
            plugins: ['remove_button'],
            placeholder: '选择种类',
            options: [{value: 'header'}, {value: 'payload'}, {value: 'request'}, {value: 'response'}, {value: 'subPayload'}],
            render: {
                option: function (data, escape) {
                    return `<div>${kindFormatter(data.value)}</div>`;
                },
                item: function (data, escape) {
                    return `<div>${kindFormatter(data.value)}</div>`;
                }
            }
        });
        if (this.id !== 'kind') {
            tomSelect.removeOption('subPayload');
            tomSelect.setValue([Object.keys(tomSelect.options)[0]]);
            $(this).data('alk-init-value', Object.keys(tomSelect.options)[0]);
        }
    });
}

function typeFormatter(key) {
    switch (key) {
        case 'iso':
            return `<span class="badge bg-success">8583</span>`;
        case 'fixed':
            return `<span class="badge bg-primary">固定格式</span>`
        default:
            return `<span class="badge bg-secondary">/</span>`;
    }
}

function initTypeSelect() {
    $(".alk-select-type").each(function () {
        let tomSelect = new TomSelect(this, {
            plugins: ['remove_button'],
            placeholder: '选择类型',
            options: [{value: 'iso', text: '8583'}, {value: 'fixed', text: '固定格式'}],
            render: {
                option: function (data, escape) {
                    return `<div>${typeFormatter(data.value)}</div>`;
                },
                item: function (data, escape) {
                    return `<div>${typeFormatter(data.value)}</div>`;
                }
            }
        });
        if (this.id !== 'type') {
            tomSelect.setValue([Object.keys(tomSelect.options)[0]]);
            $(this).data('alk-init-value', Object.keys(tomSelect.options)[0]);
        }
    });
}

function enabledFormatter(arg) {
    if (arg === true || arg === 'true') {
        return `<span class="badge bg-success">正常</span>`;
    }
    return `<span class="badge bg-danger">禁用</span>`;
}

function initEnabledSelect() {
    $(".alk-select-enabled").each(function () {
        let tomSelect = new TomSelect(this, {
            plugins: ['remove_button'],
            placeholder: '选择状态',
            options: [{value: 'true', text: '正常'}, {value: 'false', text: '禁用'}],
            items: ['true'],
            render: {
                option: function (data, escape) {
                    return `<div>${enabledFormatter(data.value)}</div>`;
                },
                item: function (data, escape) {
                    return `<div>${enabledFormatter(data.value)}</div>`;
                }
            }
        });
        $(this).data('alk-init-value', tomSelect.items[0]);
    });
}
